package productsearch.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import productsearch.models.page.PageDto;
import productsearch.models.product.ProductDto;
import productsearch.service.ProductService;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

  private final ProductService productService;


  @GetMapping
  public ResponseEntity<PageDto<ProductDto>> getProducts(
      @RequestParam(required = false) String search,
      @RequestParam(required = false) List<Long> categories,
      @RequestParam(required = false) List<Long> brands,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size

  ) {
    return ResponseEntity.ok(productService.getProducts(search, brands,categories,size,page));
  }

}
