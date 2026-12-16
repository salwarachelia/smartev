package com.smartev;

import com.smartev.dao.RecommendationRepository.RecommendationRow;
import com.smartev.model.RecommendationCandidate;
import com.smartev.model.RecommendationRequest;
import com.smartev.service.RecommendationService;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Jalankan dengan -ea; cek rumus dan filter anggaran tanpa MySQL. */
public class RecommendationServiceCheck {
    public static void main(String[] args) throws Exception {
        RecommendationService service = new RecommendationService(request -> List.of(
                new RecommendationRow("CHG-001", "Standard", "Jakarta Pusat", "STANDARD", new BigDecimal("22"), new BigDecimal("2500"), 0),
                new RecommendationRow("CHG-002", "Fast", "Jakarta Pusat", "FAST", new BigDecimal("120"), new BigDecimal("3200"), 90)));
        RecommendationRequest request = new RecommendationRequest("CCS2", "Jakarta Pusat",
                new BigDecimal("20"), new BigDecimal("200000"), LocalDateTime.of(2026, 12, 16, 18, 30));
        List<RecommendationCandidate> candidates = service.candidates(request);
        assert candidates.size() == 2;
        assert candidates.get(0).durationMinutes() == 55;
        assert candidates.get(0).estimatedCost().equals(new BigDecimal("50000"));
        assert service.firstAvailable(candidates).chargerId().equals("CHG-001");
        assert service.bestScore(candidates).chargerId().equals("CHG-002");
        assert service.bestScore(candidates).score().equals(new BigDecimal("67.34"));
        System.out.println("PASS: kandidat kompatibel, estimasi, First Available, dan skor manual.");
    }
}
