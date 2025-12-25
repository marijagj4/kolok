package mk.ukim.finki.wp.june2025g1.service.specifications;

import mk.ukim.finki.wp.june2025g1.model.Industry;
import mk.ukim.finki.wp.june2025g1.model.Startup;
import org.springframework.data.jpa.domain.Specification;

public class FieldFilterSpecification  {

    public static Specification<Startup> filter(
            String name,
            Double valuation,
            Integer yearFounded,
            Industry industry,
            Long founderId
    ) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (name != null && !name.isEmpty()) {
                predicate = cb.and(
                        predicate,
                        cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%")
                );
            }

            if (valuation != null) {
                predicate = cb.and(predicate, cb.equal(root.get("valuation"), valuation));
            }

            if (yearFounded != null) {
                predicate = cb.and(predicate, cb.equal(root.get("yearFounded"), yearFounded));
            }

            if (industry != null) {
                predicate = cb.and(predicate, cb.equal(root.get("industry"), industry));
            }

            if (founderId != null) {
                predicate = cb.and(predicate, cb.equal(root.get("founder").get("id"), founderId));
            }

            return predicate;
        };
    }
}
