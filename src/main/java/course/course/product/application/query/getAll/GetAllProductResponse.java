package course.course.product.application.query.getAll;

import course.course.common.domain.PaginationResult;
import course.course.product.domain.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetAllProductResponse {
    private PaginationResult<Product> productsPage;
}
