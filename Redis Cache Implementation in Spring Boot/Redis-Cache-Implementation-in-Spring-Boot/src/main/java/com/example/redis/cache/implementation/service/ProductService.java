package com.example.redis.cache.implementation.service;







import com.example.redis.cache.implementation.entity.Product;
import com.example.redis.cache.implementation.request.ProductCreateRequest;

import java.util.List;

public interface ProductService {

    void createProduct(Product product);

    Product findProductById(Long productId);

    List<Product> getProducts();

    List<Product> findProductByActiveTrueAndKeyword(String searchKeyword);

    void deleteProductById(Long productId);

    Product updateProduct(ProductCreateRequest productCreateRequest, Long productId);


}
