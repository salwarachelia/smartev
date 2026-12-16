package com.smartev.service;

import com.smartev.dao.MasterDataDao.Type;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/** Pertukaran XLSX; validasi file selesai sebelum transaksi database dimulai. */
public final class ExcelService {
    public void exportReport(Path file, String[] headers, List<Object[]> rows) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); var output = Files.newOutputStream(file)) {
            Sheet sheet = workbook.createSheet("Laporan SmartEV");
            Font font = workbook.createFont(); font.setBold(true);
            CellStyle headerStyle = workbook.createCellStyle(); headerStyle.setFont(font);
            Row header = sheet.createRow(0);
            for (int column = 0; column < headers.length; column++) {
                Cell cell = header.createCell(column); cell.setCellValue(headers[column]); cell.setCellStyle(headerStyle);
            }
            for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
                Row row = sheet.createRow(rowIndex + 1);
                for (int column = 0; column < headers.length; column++) setCell(row.createCell(column), rows.get(rowIndex)[column]);
            }
            sheet.createFreezePane(0, 1);
            for (int column = 0; column < headers.length; column++) sheet.autoSizeColumn(column);
            workbook.write(output);
        }
    }

    public List<Map<String, Object>> readMaster(Path file, Type type) throws IOException {
        try (var input = Files.newInputStream(file); Workbook workbook = new XSSFWorkbook(input)) {
            if (workbook.getNumberOfSheets() == 0) throw new IllegalArgumentException("Workbook tidak memiliki sheet.");
            Sheet sheet = workbook.getSheetAt(0);
            List<String> columns = importColumns(type);
            Row header = sheet.getRow(0);
            if (header == null) throw new IllegalArgumentException("Header workbook wajib tersedia.");
            DataFormatter formatter = new DataFormatter();
            for (int column = 0; column < columns.size(); column++) {
                if (!columns.get(column).equals(formatter.formatCellValue(header.getCell(column))))
                    throw new IllegalArgumentException("Header kolom " + (column + 1) + " harus " + columns.get(column) + ".");
            }
            List<Map<String, Object>> rows = new ArrayList<>();
            for (int index = 1; index <= sheet.getLastRowNum(); index++) {
                Row source = sheet.getRow(index);
                if (blank(source, columns.size(), formatter)) continue;
                Map<String, Object> row = new LinkedHashMap<>();
                for (int column = 0; column < columns.size(); column++) {
                    String value = source == null ? "" : formatter.formatCellValue(source.getCell(column)).trim();
                    row.put(columns.get(column), value);
                }
                validateRequired(type, row, index + 1);
                convertNumbers(type, row, index + 1);
                rows.add(row);
            }
            return rows;
        }
    }

    public static List<String> importColumns(Type type) {
        return type == Type.USER
                ? List.of("user_id", "username", "full_name", "email", "password", "role", "is_active")
                : type.columns();
    }

    private static boolean blank(Row row, int columns, DataFormatter formatter) {
        if (row == null) return true;
        for (int column = 0; column < columns; column++) if (!formatter.formatCellValue(row.getCell(column)).isBlank()) return false;
        return true;
    }

    private static void convertNumbers(Type type, Map<String, Object> row, int excelRow) {
        String numeric = switch (type) {
            case EV -> "battery_capacity_kwh";
            case CHARGER -> "max_power_kw";
            case TARIFF -> "price_per_kwh";
            default -> null;
        };
        if (numeric == null) return;
        try {
            BigDecimal value = new BigDecimal(String.valueOf(row.get(numeric)));
            if ((type == Type.TARIFF && value.signum() < 0) || (type != Type.TARIFF && value.signum() <= 0)) throw new NumberFormatException();
            row.put(numeric, value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Baris " + excelRow + ": " + numeric + " harus angka valid.");
        }
    }

    private static void validateRequired(Type type, Map<String, Object> row, int excelRow) {
        for (Map.Entry<String, Object> entry : row.entrySet()) {
            if (!"active_until".equals(entry.getKey()) && String.valueOf(entry.getValue()).isBlank())
                throw new IllegalArgumentException("Baris " + excelRow + ": " + entry.getKey() + " wajib diisi.");
        }
        if (type == Type.TARIFF) try {
            LocalDate.parse(String.valueOf(row.get("active_from")));
            if (!String.valueOf(row.get("active_until")).isBlank()) LocalDate.parse(String.valueOf(row.get("active_until")));
        } catch (java.time.format.DateTimeParseException exception) {
            throw new IllegalArgumentException("Baris " + excelRow + ": tanggal harus yyyy-MM-dd.");
        }
    }

    private static void setCell(Cell cell, Object value) {
        if (value instanceof Number number) cell.setCellValue(number.doubleValue());
        else cell.setCellValue(value == null ? "" : String.valueOf(value));
    }
}
