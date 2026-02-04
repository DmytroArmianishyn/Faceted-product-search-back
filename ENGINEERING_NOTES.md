# Engineering Notes

## 1.Key tradeoffs:

###  Facet Calculation Strategy
Decision: Calculate facets via aggregation queries instead of pre-computed counts.
Tradeoff:

- Problem: Extra DB queries on every filter change
- Benefit: Always accurate counts reflecting current filter state 
- Benefit: Simpler caching strategy - no invalidation needed
- Benefit: Handles dynamic inventory changes immediately



### URL State Management
Decision: Store all filter state in URL query parameters instead of local React state.

Tradeoff:

- Problem: More complex state synchronization logic
- Benefit: Shareable/bookmarkable search results
- Benefit: Browser back/forward works correctly
- Benefit: No state loss on page refresh

### Fetch Strategy for Facets
Decision: Separate paginated endpoints for brands and categories rather than single combined facet endpoint.
Tradeoff:

- Problem: Two HTTP requests instead of one
- Benefit: Independent pagination - user can load 10 brands but 50 categories
- Benefit: Smaller payload sizes per request

### 

### Index
Decision: To speed up data retrieval from the database
#### Index 1: GIN Trigram (idx_product_name_lower_trgm) CREATE INDEX idx_product_name_lower_trgm ON products USING gin(lower(name) gin_trgm_ops);
- Before: 56.212 ms 
- After: 0.101 ms 
- Improvement: 556x faster

#### Index 2: Brand B-tree (idx_product_brand_id) CREATE INDEX idx_product_brand_id ON products(brand_id);
- Before: 1.336 ms 
- After: 0.076 ms 
- Improvement: 17.6x faster

## 2. Project expansion

### Response Caching:
Description: Add Redis for facet results (TTL: 5 minutes)

### Add more indexes:

Description: Can try adding more indexes to the link between categories and products to search by category faster.

### Adding the liquiBase mechanism 

Description: Thanks to this mechanism, you will be able to see the history of the database architecture, since changes can only be made in the changset files.

## 3. Non-Trivial Edge Case: Empty Filter Lists & Query Plan Caching

### The Problem

When users deselect all filters, the filter list becomes empty (`brandIds = []`). This creates two challenges:

### 1.SQL Syntax Error: PostgreSQL rejects `WHERE brand_id IN ()` as invalid syntax
### 2. Performance Degradation: Dynamic query building prevents plan caching

### Naive Solution 
```java
Specification spec = Specification.where(null);
if (brandIds != null && !brandIds.isEmpty()) {
    spec = spec.and((root, query, cb) -> 
        root.get("brand").get("id").in(brandIds));
}
```

### Problem: Query structure changes based on parameters- PostgreSQL cannot cache execution plan
```sql
-- Request 1: No filters
SELECT * FROM products WHERE name LIKE '%laptop%';

-- Request 2: With filters  
SELECT * FROM products WHERE name LIKE '%laptop%' AND brand_id IN (1,2,3);

-- Different SQL statements = different plans = no cache reuse
```

### My Solution

Use a conditional boolean parameter to keep query structure constant:
```java
@Query("""
  SELECT ... FROM Product p
  LEFT JOIN p.brand b
  WHERE (:q IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :q, '%')))
    AND (:brandsEmpty = TRUE OR b.id IN :brandIds)
  GROUP BY ...
""")
Page topCategoriesForFilters(
    @Param("q") String q,
    @Param("brandIds") List brandIds,
    @Param("brandsEmpty") boolean brandsEmpty, 
    Pageable pageable
);
```
### Key insight: Query structure remains identical- same execution plan used for all requests, only parameters change.
