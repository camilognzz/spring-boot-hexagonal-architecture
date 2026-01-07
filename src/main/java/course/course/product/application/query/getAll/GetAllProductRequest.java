package course.course.product.application.query.getAll;

import course.course.common.application.mediator.Request;
import course.course.common.domain.PaginationQuery;
import course.course.product.domain.entity.ProductFilter;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetAllProductRequest implements Request<GetAllProductResponse> {

    PaginationQuery paginationQuery;

    ProductFilter productFilter;
}
