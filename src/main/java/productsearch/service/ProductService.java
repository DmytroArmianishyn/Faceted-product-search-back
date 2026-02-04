package productsearch.service;

import java.util.List;
import org.springframework.data.domain.Page;
import productsearch.models.entity.Product;
import productsearch.models.page.PageDto;
import productsearch.models.product.ProductDto;

public interface ProductService {

  PageDto<ProductDto> getProducts(String q,List<Long> brandIds, List<Long> categoryIds,int size,int page);

}
