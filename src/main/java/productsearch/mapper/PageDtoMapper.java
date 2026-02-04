package productsearch.mapper;

import java.util.List;
import java.util.function.Function;
import org.springframework.data.domain.Page;
import productsearch.models.page.PageDto;

public class PageDtoMapper {
  private PageDtoMapper() {
  }

  public static <E, D> PageDto<D> fromPage(
      Page<E> page,
      Function<E, D> mapper
  ) {
    List<D> content = page.getContent()
        .stream()
        .map(mapper)
        .toList();

    return new PageDto<>(
        content,
        page.getNumber(),
        page.getSize(),
        page.getTotalElements(),
        page.getTotalPages()
    );
  }

  public static <E> PageDto<E> fromPageWithoutMapper(
      Page<E> page
  ) {
    return new PageDto<>(
        page.getContent(),
        page.getNumber(),
        page.getSize(),
        page.getTotalElements(),
        page.getTotalPages()
    );
  }
}
