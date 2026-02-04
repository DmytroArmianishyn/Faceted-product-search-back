package productsearch.models.facet;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FacetOptionDto {

  private Long id;
  private String value;
  private long count;

}
