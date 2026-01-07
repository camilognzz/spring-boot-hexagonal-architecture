package course.course.product.application.query.getById;

import course.course.product.domain.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetProductByIdResponse {
    private Product product;
}
