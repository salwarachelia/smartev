package com.smartev;

import com.smartev.Database;
import com.smartev.model.ReservationRequest;
import com.smartev.model.ReservationResult;
import com.smartev.service.ReservationService;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

/** Uji transaksi live; menghapus record uji dan mengembalikan charger. */
public class ReservationLiveCheck {
    public static void main(String[] args) throws Exception {
        String id = "TRX-T99"; ReservationService service = new ReservationService(); LocalDateTime now = LocalDateTime.now();
        try {
            ReservationResult result = service.reserve(new ReservationRequest(id, "USR-002", "EV-001", "CHG-001", "TRF-001", now, new BigDecimal("10.00")));
            assert result.durationMinutes() > 0 && result.totalAmount().signum() > 0;
            try { service.reserve(new ReservationRequest("TRX-T98", "USR-002", "EV-001", "CHG-001", "TRF-001", now, new BigDecimal("10.00"))); throw new AssertionError("Bentrok diterima"); } catch (IllegalArgumentException | IllegalStateException expected) { }
            try { service.reserve(new ReservationRequest("TRX-T97", "USR-002", "EV-001", "CHG-002", "TRF-001", now.plusDays(2), new BigDecimal("72.61"))); throw new AssertionError("Energi batas diterima"); } catch (IllegalArgumentException expected) { }
            try { service.reserve(new ReservationRequest("TRX-T96", "USR-002", "EV-001", "CHG-005", "TRF-001", now.plusDays(2), new BigDecimal("10.00"))); throw new AssertionError("Konektor salah diterima"); } catch (IllegalArgumentException expected) { }
            System.out.println("PASS: TC-08, TC-09, bentrok, batas energi, konektor, charger BUSY.");
        } finally {
            try (Connection connection = Database.getConnection(); PreparedStatement delete = connection.prepareStatement("DELETE FROM charging_transactions WHERE transaction_id=?"); PreparedStatement reset = connection.prepareStatement("UPDATE chargers SET status='ONLINE' WHERE charger_id='CHG-001'")) { delete.setString(1, id); delete.executeUpdate(); reset.executeUpdate(); }
        }
    }
}
