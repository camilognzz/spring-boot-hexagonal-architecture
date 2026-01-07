package course.course.product.application.command.delete;

import course.course.common.application.mediator.RequestHandler;
import course.course.product.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class DeleteProductHandler implements RequestHandler<DeleteProductRequest, Void> {

    private final ProductRepository productRepository;

    @Override
    public Void handle(DeleteProductRequest request) {

        System.out.println("Eliminando producto " + request.getId() + " ...");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info("Deleting product with id {}", request.getId());

        productRepository.deleteById(request.getId());

        log.info("Deleted product with id {}", request.getId());

        System.out.println("Producto eliminado " + request.getId() + " ...");
        return null;
    }


    @Override
    public Class<DeleteProductRequest> getRequestType() {
        return DeleteProductRequest.class;
    }
}