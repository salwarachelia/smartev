package com.smartev.service;

import com.smartev.dao.RecommendationRepository;
import com.smartev.dao.RecommendationRepository.RecommendationRow;
import com.smartev.model.RecommendationCandidate;
import com.smartev.model.RecommendationRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Rekomendasi transparan: harga 35%, durasi 30%, antrean 25%, Fast 10%. */
public final class RecommendationService {
    private final RecommendationRepository repository;

    public RecommendationService(RecommendationRepository repository) {
        this.repository = repository;
    }

    public List<RecommendationCandidate> candidates(RecommendationRequest request) throws SQLException {
        List<RecommendationCandidate> candidates = new ArrayList<>();
        for (RecommendationRow row : repository.findCandidates(request)) {
            BigDecimal cost = request.energyKwh().multiply(row.pricePerKwh()).setScale(0, RoundingMode.HALF_UP);
            if (cost.compareTo(request.budget()) > 0) continue;
            int duration = request.energyKwh().divide(row.powerKw(), 8, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("60")).setScale(0, RoundingMode.CEILING).intValueExact();
            candidates.add(new RecommendationCandidate(row.chargerId(), row.chargerName(), row.location(),
                    row.chargerType(), row.powerKw(), row.pricePerKwh(), row.waitMinutes(), duration, cost, BigDecimal.ZERO));
        }
        return score(candidates);
    }

    public RecommendationCandidate firstAvailable(List<RecommendationCandidate> candidates) {
        return candidates.stream().min(Comparator.comparingInt(RecommendationCandidate::waitMinutes)
                .thenComparing(RecommendationCandidate::chargerId)).orElse(null);
    }

    public RecommendationCandidate bestScore(List<RecommendationCandidate> candidates) {
        return candidates.stream().max(Comparator.comparing(RecommendationCandidate::score)
                .thenComparing(RecommendationCandidate::chargerId, Comparator.reverseOrder())).orElse(null);
    }

    private List<RecommendationCandidate> score(List<RecommendationCandidate> candidates) {
        BigDecimal minCost = candidates.stream().map(RecommendationCandidate::estimatedCost)
                .filter(cost -> cost.signum() > 0).min(BigDecimal::compareTo).orElse(BigDecimal.ONE);
        int minDuration = candidates.stream().mapToInt(RecommendationCandidate::durationMinutes).min().orElse(1);
        int maxWait = candidates.stream().mapToInt(RecommendationCandidate::waitMinutes).max().orElse(1);
        List<RecommendationCandidate> scored = new ArrayList<>();
        for (RecommendationCandidate item : candidates) {
            BigDecimal price = item.estimatedCost().signum() == 0 ? BigDecimal.valueOf(35)
                    : BigDecimal.valueOf(35).multiply(minCost.divide(item.estimatedCost(), 8, RoundingMode.HALF_UP));
            BigDecimal duration = BigDecimal.valueOf(30L * minDuration)
                    .divide(BigDecimal.valueOf(item.durationMinutes()), 8, RoundingMode.HALF_UP);
            BigDecimal wait = BigDecimal.valueOf(25L * (maxWait - item.waitMinutes())).divide(BigDecimal.valueOf(maxWait), 8, RoundingMode.HALF_UP);
            BigDecimal score = price.add(duration).add(wait).add(item.isFast() ? BigDecimal.TEN : BigDecimal.ZERO)
                    .setScale(2, RoundingMode.HALF_UP);
            scored.add(new RecommendationCandidate(item.chargerId(), item.chargerName(), item.location(), item.chargerType(),
                    item.powerKw(), item.pricePerKwh(), item.waitMinutes(), item.durationMinutes(), item.estimatedCost(), score));
        }
        return scored;
    }
}
