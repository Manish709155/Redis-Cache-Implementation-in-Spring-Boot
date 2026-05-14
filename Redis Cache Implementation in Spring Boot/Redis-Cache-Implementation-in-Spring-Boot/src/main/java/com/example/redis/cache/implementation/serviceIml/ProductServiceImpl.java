package com.example.redis.cache.implementation.serviceIml;




import com.example.redis.cache.implementation.entity.Product;
import com.example.redis.cache.implementation.repository.ProductRepository;
import com.example.redis.cache.implementation.request.ProductCreateRequest;
import com.example.redis.cache.implementation.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private  final ProductRepository productRepository;

    @Override
    public void createProduct(Product product) {

        productRepository.save(product);
    }

    @Override
    @Cacheable(value="products",key="#productId")
    public Product findProductById(Long productId) {
        return productRepository.findByActiveTrueAndAndDeletedFalseAndId(productId);
    }

    @Override
    @Cacheable(value = "productsList", key = "'allProducts'")
    public List<Product> getProducts() {
        return productRepository.getProducts();
    }

    @Override
    @Cacheable(
            value = "productsListByActiveTrueAndKeyword",
            key = "#searchKeyword.replace(' ', '_')"
    )
    public List<Product> findProductByActiveTrueAndKeyword(String searchKeyword) {
        return productRepository.findProductByActiveTrueAndDeletedFalseAndKeyword(searchKeyword);
    }

    @Override
    @CacheEvict(value="products",key="#productId")
    public void deleteProductById(Long productId) {
        productRepository.deleteById(productId);
    }

    @Override
    @CachePut(value="products",key="#productId")
    public Product updateProduct(ProductCreateRequest productCreateRequest,Long productId){
        Product product = productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product is not found with id: "+productId));
        product.setName(productCreateRequest.getName());
        product.setCategory(productCreateRequest.getCategory());
        product.setPrice(productCreateRequest.getPrice());
        product.setDescription(productCreateRequest.getDescription());
        product.setImageUrl(productCreateRequest.getImageUrl());
        product.setCreatedOn(LocalDateTime.now());
        product.setUpdatedOn(LocalDateTime.now());
        product.setStockQuantity(productCreateRequest.getStockQuantity());
        productRepository.save(product);
        return product;

    }
}
