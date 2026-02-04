package productsearch.service.impl;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import productsearch.mapper.PageDtoMapper;
import productsearch.mapper.ProductMapper;
import productsearch.models.entity.Product;
import productsearch.models.page.PageDto;
import productsearch.models.product.ProductDto;
import productsearch.repository.ProductRepository;
import productsearch.service.ProductService;
import productsearch.service.specification.ProductSpecifications;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

  private final ProductRepository productRepository;
  private final ProductMapper productMapper;

  @Override
  public PageDto<ProductDto> getProducts(String q, List<Long> brandIds, List<Long> categoryIds,
      int size,
      int page) {

    Pageable pageable = PageRequest.of(
        Math.max(page, 0),
        Math.max(size, 1));

    Specification<Product> spec = Specification.allOf(
        ProductSpecifications.withFilters(q, brandIds, categoryIds)
    );
    Page<Product> productsPage = productRepository.findAll(spec, pageable);

    return PageDtoMapper.fromPage(productsPage, productMapper::productToProductDto);
  }
}
