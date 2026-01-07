package course.course.product.application.command.update;

import course.course.common.application.mediator.Request;
import course.course.review.domain.Review;
import lombok.Data;

@Data
public class UpdateProductRequest implements Request<Void> {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String provider;
    private Review review;
    private Long categoryId;
}