package productsearch.models.product;

import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProductDto {
  private String id;
  private String name;
  private String image;
  private String brandName;
  private List<String> categoriesNames;

}
