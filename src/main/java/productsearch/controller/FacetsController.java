package productsearch.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import productsearch.models.facet.FacetOptionDto;
import productsearch.models.page.PageDto;
import productsearch.service.FacetsService;

@RestController
@RequestMapping("/facets")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FacetsController {

  private final FacetsService facetsService;

  @GetMapping("/brand")
  public ResponseEntity<PageDto<FacetOptionDto>> getBrands(
      @RequestParam(required = false) String search,
      @RequestParam(required = false) List<Long> categories,
      @RequestParam(required = false) List<Long> brands,
      @RequestParam(defaultValue = "0") int pageBrand,
      @RequestParam(defaultValue = "10") int sizeBrand
  ) {
    return ResponseEntity.ok(
        facetsService.getFacetsBrand(search, categories, brands, sizeBrand, pageBrand));
  }


  @GetMapping("/category")
  public ResponseEntity<PageDto<FacetOptionDto>> getCategory(
      @RequestParam(required = false) String search,
      @RequestParam(required = false) List<Long> categories,
      @RequestParam(required = false) List<Long> brands,
      @RequestParam(defaultValue = "0") int pageCategory,
      @RequestParam(defaultValue = "10") int sizeCategory
  ) {
    return ResponseEntity.ok(
        facetsService.getFacetsCategory(search, categories, brands, sizeCategory, pageCategory));
  }

}
