package course.course.product.domain.entity;

import course.course.category.domain.Category;
import course.course.productDetail.domain.ProductDetail;
import course.course.review.domain.Review;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class Product {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private String image;

    private ProductDetail productDetail;
    private List<Review> reviews;
    private List<Category> categories;
}