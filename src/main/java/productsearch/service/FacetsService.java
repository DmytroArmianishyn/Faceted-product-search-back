package productsearch.service;

import java.util.List;
import productsearch.models.facet.FacetOptionDto;
import productsearch.models.facet.FacetsDto;
import productsearch.models.page.PageDto;

public interface FacetsService {


  PageDto<FacetOptionDto> getFacetsBrand(String search,List<Long> categories,List<Long> brands,int sizeBrand,int pageBrand);
  PageDto<FacetOptionDto>  getFacetsCategory(String search,List<Long> categories,List<Long> brands,int sizeCategory,int pageCategory);
}
