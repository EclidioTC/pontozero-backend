package mz.pontozero.api.specification;

import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import mz.pontozero.api.entity.Plot;
import org.springframework.data.jpa.domain.Specification;

public final class PlotSpecifications {

    private PlotSpecifications() {
    }

    public static Specification<Plot> withFilters(
        String province,
        String city,
        String neighborhood,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        BigDecimal minArea,
        String documentStatus
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("listingStatus"), "AVAILABLE"));

            if (province != null && !province.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("province")), province.trim().toLowerCase()));
            }
            if (city != null && !city.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("city")), city.trim().toLowerCase()));
            }
            if (neighborhood != null && !neighborhood.isBlank()) {
                predicates.add(
                    cb.like(cb.lower(root.get("neighborhood")), "%" + neighborhood.trim().toLowerCase() + "%")
                );
            }
            if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("priceMzn"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("priceMzn"), maxPrice));
            }
            if (minArea != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("areaSqm"), minArea));
            }
            if (documentStatus != null && !documentStatus.isBlank()) {
                predicates.add(
                    cb.equal(cb.upper(root.get("documentStatus")), documentStatus.trim().toUpperCase())
                );
            }

            if (query != null && Long.class != query.getResultType()) {
                query.orderBy(cb.desc(root.get("createdAt")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}