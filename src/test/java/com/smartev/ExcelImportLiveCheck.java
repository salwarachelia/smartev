package com.smartev;

import com.smartev.dao.MasterDataDao.Type;
import com.smartev.model.User;
import com.smartev.service.ExcelService;
import com.smartev.service.MasterDataService;
import com.smartev.service.Session;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Live check: duplicate row rolls back the whole XLSX master import. */
public class ExcelImportLiveCheck {
    public static void main(String[] args) throws Exception {
        String id = "CHG-XLSX-T";
        MasterDataService masters = new MasterDataService();
        ExcelService excel = new ExcelService();
        Path file = Files.createTempFile("smartev-import-", ".xlsx");
        Session.start(new User("USR-001", "Admin SmartEV", "ADMIN"));
        try {
            try { masters.delete(Type.CHARGER, id); } catch (Exception ignored) { }
            String[] headers = ExcelService.importColumns(Type.CHARGER).toArray(String[]::new);
            Object[] first = {id, "Charger Rollback", "Lab", "STANDARD", "CCS2", 22, "ONLINE"};
            excel.exportReport(file, headers, List.<Object[]>of(first, first));
            try { masters.importRows(Type.CHARGER, excel.readMaster(file, Type.CHARGER)); throw new AssertionError("Duplikasi diterima."); }
            catch (java.sql.SQLException expected) { }
            if (masters.list(Type.CHARGER).stream().anyMatch(row -> id.equals(row.get("charger_id"))))
                throw new AssertionError("Rollback impor gagal.");
            System.out.println("PASS: TC-10 rollback impor XLSX.");
        } finally {
            try { masters.delete(Type.CHARGER, id); } catch (Exception ignored) { }
            Session.clear(); Files.deleteIfExists(file);
        }
    }
}
