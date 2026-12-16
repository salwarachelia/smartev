package com.smartev;

import com.smartev.dao.JdbcRecommendationRepository;
import com.smartev.model.RecommendationCandidate;
import com.smartev.model.RecommendationRequest;
import com.smartev.service.RecommendationService;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Verifikasi seed TC-12 terhadap database aktif tanpa menulis data. */
public class RecommendationLiveCheck {
    public static void main(String[] args) throws Exception {
        RecommendationService service = new RecommendationService(new JdbcRecommendationRepository());
        RecommendationRequest request = new RecommendationRequest("CCS2", "Jakarta Pusat", new BigDecimal("20"), new BigDecimal("200000"), LocalDateTime.of(2026, 12, 16, 18, 30));
        List<RecommendationCandidate> candidates = service.candidates(request);
        assert candidates.stream().noneMatch(candidate -> !candidate.chargerId().startsWith("CHG-"));
        RecommendationCandidate standard = candidates.stream().filter(candidate -> "CHG-001".equals(candidate.chargerId())).findFirst().orElseThrow();
        RecommendationCandidate fast = candidates.stream().filter(candidate -> "CHG-002".equals(candidate.chargerId())).findFirst().orElseThrow();
        assert standard.waitMinutes() == 0 && fast.waitMinutes() == 90;
        assert "CHG-001".equals(service.firstAvailable(candidates).chargerId());
        assert "CHG-002".equals(service.bestScore(candidates).chargerId());
        System.out.println("PASS: TC-12 seed Fast penuh, Standard tersedia, dua algoritma berbeda.");
    }
}
