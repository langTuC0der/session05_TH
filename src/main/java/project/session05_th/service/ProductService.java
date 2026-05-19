package project.session05_th.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import project.session05_th.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getProducts();
    Page<Product> getProducts(Pageable pageable);
    Product getProductById(Long id);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
}
