package course.course.product.application.query.getById;

import course.course.product.domain.entity.Product;
import course.course.product.domain.exception.ProductNotFoundException;
import course.course.product.domain.port.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetProductByIdHandlerTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private GetProductByIdHandler handler;

    @Test
    void shouldReturnProductWhenFound(){
        long productId = 1L;
        Product mockProduct = Product.builder().id(productId).build();
        GetProductByIdRequest request = new GetProductByIdRequest(productId);
        when(productRepository.findById(productId)).thenReturn(Optional.of(mockProduct));

        GetProductByIdResponse response = handler.handle(request);

        assertNotNull(response);
        assertEquals(mockProduct, response.getProduct());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound(){
        long productId = 1L;
        GetProductByIdRequest request = new GetProductByIdRequest(productId);
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> handler.handle(request));
    }

}