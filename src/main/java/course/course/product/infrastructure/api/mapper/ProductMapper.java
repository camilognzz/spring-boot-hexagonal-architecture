package course.course.product.infrastructure.api.mapper;

import course.course.category.domain.Category;
import course.course.product.application.command.create.CreateProductRequest;
import course.course.product.application.command.update.UpdateProductRequest;
import course.course.product.domain.entity.Product;
import course.course.product.infrastructure.api.dto.CreateProductDto;
import course.course.product.infrastructure.api.dto.ProductDto;
import course.course.product.infrastructure.api.dto.ReviewDto;
import course.course.product.infrastructure.api.dto.UpdateProductDto;
import course.course.review.domain.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProductMapper {

    CreateProductRequest mapToCreateProductRequest(CreateProductDto createProductDto);

    UpdateProductRequest mapToUpdateProductRequest(UpdateProductDto updateProductDto);

    @Mapping(target = "provider", source = "productDetail.provider")
    ProductDto mapToProductDto(Product product);

    @Mapping(target = "product", ignore = true)
    Review mapToReview(ReviewDto reviewDto);

    default List<String> mapToCategoryNames(List<Category> categories) {
        return categories.stream().map(Category::getName).toList();
    }
}
