package com.smartev;

import com.smartev.dao.MasterDataDao.Type;
import com.smartev.service.ExcelService;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/** Runnable check for XLSX headers, rows, and invalid numeric input. */
public class ExcelServiceCheck {
    public static void main(String[] args) throws Exception {
        ExcelService excel = new ExcelService();
        Path evidence = Path.of("05_DataPengujian");
        Files.createDirectories(evidence);
        Path exported = evidence.resolve("Hasil_Export.xlsx");
        excel.exportReport(exported, new String[] {"Lokasi", "Sesi selesai", "Energi (kWh)", "Pendapatan (Rp)"},
                List.<Object[]>of(new Object[] {"Jakarta", 2, 56, 140000}, new Object[] {"Bandung", 3, 78, 195000}));
        Path imported = evidence.resolve("Data_Import.xlsx");
        String[] headers = ExcelService.importColumns(Type.CHARGER).toArray(String[]::new);
        excel.exportReport(imported, headers, List.<Object[]>of(new Object[] {"CHG-IMP-01", "Charger Import", "Lab SmartEV", "STANDARD", "CCS2", 22, "ONLINE"}));
        List<Map<String, Object>> rows = excel.readMaster(imported, Type.CHARGER);
        require(rows.size() == 1 && "CHG-IMP-01".equals(rows.getFirst().get("charger_id")), "Baris impor tidak sesuai.");
        Path invalid = Files.createTempFile("smartev-invalid-", ".xlsx");
        excel.exportReport(invalid, headers, List.<Object[]>of(new Object[] {"CHG-BAD-01", "Charger Salah", "Lab", "STANDARD", "CCS2", 0, "ONLINE"}));
        try { excel.readMaster(invalid, Type.CHARGER); throw new AssertionError("Angka tidak valid diterima."); }
        catch (IllegalArgumentException expected) { require(expected.getMessage().contains("Baris 2"), "Nomor baris salah."); }
        Files.deleteIfExists(invalid);
        require(Files.size(exported) > 0 && Files.size(imported) > 0, "Workbook kosong.");
        System.out.println("PASS: TC-11 dan validasi file TC-10.");
    }
    private static void require(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
}
