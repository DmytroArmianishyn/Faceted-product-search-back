package productsearch.service.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import productsearch.mapper.PageDtoMapper;
import productsearch.models.facet.FacetsDto;
import productsearch.models.facet.FacetOptionDto;
import productsearch.models.page.PageDto;
import productsearch.repository.ProductRepository;
import productsearch.service.FacetsService;

@Service
@RequiredArgsConstructor
public class FacetsServiceImpl implements FacetsService {

  private final ProductRepository productRepository;





  @Override
  public PageDto<FacetOptionDto> getFacetsBrand(String search, List<Long> categories, List<Long> brands,
      int sizeBrand, int pageBrand) {
    boolean categoriesEmpty = categories == null || categories.isEmpty();
    Pageable pageableBrand = PageRequest.of(
        Math.max(pageBrand, 0),
        Math.max(sizeBrand, 1));
    Page<FacetOptionDto> facetsBrands = productRepository.
        topBrandsForFilters(search, categories, categoriesEmpty, pageableBrand);
      return PageDtoMapper.fromPageWithoutMapper(facetsBrands);
  }

  @Override
  public PageDto<FacetOptionDto> getFacetsCategory(String search, List<Long> categories, List<Long> brands,
      int sizeCategory, int pageCategory) {
    boolean brandsEmpty = brands == null || brands.isEmpty();
    Pageable pageableCategory = PageRequest.of(
        Math.max(pageCategory, 0),
        Math.max(sizeCategory, 1));
    Page<FacetOptionDto> facetsCategories = productRepository.
        topCategoriesForFilters(search, brands, brandsEmpty, pageableCategory);
    return PageDtoMapper.fromPageWithoutMapper(facetsCategories);
  }
}
