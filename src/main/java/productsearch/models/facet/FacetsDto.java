package productsearch.models.facet;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import productsearch.models.page.PageDto;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FacetsDto {
  PageDto<FacetOptionDto> brands;
  PageDto<FacetOptionDto> categories;
}
