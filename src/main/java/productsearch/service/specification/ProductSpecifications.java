package productsearch.service.specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import productsearch.models.entity.Product;
import jakarta.persistence.criteria.Predicate;
import productsearch.models.entity.Category;
public class ProductSpecifications {



  public static Specification<Product> withFilters(
      String q,
      List<Long> brandIds,
      List<Long> categoryIds
  ) {
    return (root, query, cb) -> {
      query.distinct(true);

      List<Predicate> predicates = new ArrayList<>();

      if (q != null && !q.isBlank()) {
        String pattern = "%" + q.trim().toLowerCase() + "%";
        predicates.add(cb.like(cb.lower(root.get("name")), pattern));
      }

      if (brandIds != null && !brandIds.isEmpty()) {
        predicates.add(root.get("brand").get("id").in(brandIds));
      }

      if (categoryIds != null && !categoryIds.isEmpty()) {
        Join<Product, Category> categoryJoin = root.join("categories", JoinType.INNER);
        predicates.add(categoryJoin.get("id").in(categoryIds));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }

}
