package course.course.product.domain.port;

import course.course.common.domain.PaginationQuery;
import course.course.common.domain.PaginationResult;
import course.course.product.domain.entity.Product;
import course.course.product.domain.entity.ProductFilter;

import java.util.Optional;

public interface ProductRepository {

    Product upsert(Product product);

    Optional<Product> findById(Long id);

    PaginationResult<Product> findAll(PaginationQuery paginationQuery, ProductFilter productFilter);

    void deleteById(Long id);
}
