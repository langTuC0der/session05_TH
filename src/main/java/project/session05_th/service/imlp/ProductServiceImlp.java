package project.session05_th.service.imlp;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import project.session05_th.entity.Product;
import project.session05_th.repository.ProductRepository;
import project.session05_th.service.ProductService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImlp implements ProductService {
    public final ProductRepository productRepository;;
    @Override
    public List<Product> getProducts() {
        return List.of();
    }

    @Override
    public Page<Product> getProducts(Pageable pageable) {
        return null;
    }

    @Override
    public Product getProductById(Long id) {
        return null;
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {

    }
}
