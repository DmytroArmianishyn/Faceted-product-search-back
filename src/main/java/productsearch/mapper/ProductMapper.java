package productsearch.mapper;

import java.util.List;
import java.util.Set;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import productsearch.models.entity.Category;
import productsearch.models.entity.Product;
import productsearch.models.product.ProductDto;

@Mapper(componentModel = "spring" )
public interface ProductMapper {
  @Mapping(source = "brand.name", target = "brandName")
  @Mapping(source = "categories", target = "categoriesNames")
  ProductDto productToProductDto(Product product);

  List<ProductDto> productsToProductDtos(List<Product> products);


  default List<String> mapCategoriesToNames(Set<Category> categories) {
    if (categories == null) return List.of();
    return categories.stream()
        .map(Category::getName)
        .sorted()
        .toList();
  }
}
