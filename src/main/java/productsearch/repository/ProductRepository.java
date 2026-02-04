package productsearch.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import productsearch.models.entity.Product;
import productsearch.models.facet.FacetOptionDto;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {


  @Query(value = """
  select new productsearch.models.facet.FacetOptionDto(
    b.id,
    b.name,
    count(distinct p.id)
  )
  from Product p
  join p.brand b
  left join p.categories c
  where (:q is null or :q = '' or lower(p.name) like lower(concat('%', :q, '%')))
    and (:categoriesEmpty = true or c.id in :categoryIds)
  group by b.id, b.name
  order by count(distinct p.id) desc, b.name asc
""",
      countQuery = """
    select count(b.id)
    from Brand b
""")
  Page<FacetOptionDto> topBrandsForFilters(
      @Param("q") String q,
      @Param("categoryIds") List<Long> categoryIds,
      @Param("categoriesEmpty") boolean categoriesEmpty,
      Pageable pageable
  );

  @Query(value = """
  select new productsearch.models.facet.FacetOptionDto(
    c.id,
    c.name,
    count(distinct p.id)
  )
  from Product p
  join p.categories c
  left join p.brand b
  where (:q is null or :q = '' or lower(p.name) like lower(concat('%', :q, '%')))
    and (:brandsEmpty = true or b.id in :brandIds)
  group by c.id, c.name
  order by count(distinct p.id) desc, c.name asc
""",
      countQuery = """
  select count(distinct c.id)
  from Product p
  join p.categories c
  left join p.brand b
  where (:q is null or :q = '' or lower(p.name) like lower(concat('%', :q, '%')))
    and (:brandsEmpty = true or b.id in :brandIds)
""")
  Page<FacetOptionDto> topCategoriesForFilters(
      @Param("q") String q,
      @Param("brandIds") List<Long> brandIds,
      @Param("brandsEmpty") boolean brandsEmpty,
      Pageable pageable
  );


  @EntityGraph(attributePaths = {"categories","brand"})
  Page<Product> findAll(Specification specification,Pageable pageable);

}
