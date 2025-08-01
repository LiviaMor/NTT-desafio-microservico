package com.scarlet.productservice.service;

import com.scarlet.productservice.entity.Product;
import com.scarlet.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class ProductService {

    private final ProductRepository productRepository;

    public Product save(Product product) {
        return productRepository.save(product);
    }
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public List<Product> findByName(String name) {
            return productRepository.findByName(name);
    }
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }
    public Product updateProduct(Long id, Product productUpdate) {
        return productRepository.findById(id)
                .map(product ->{
                    product.setName(productUpdate.getName());
                    product.setDescription(productUpdate.getDescription());
                    product.setPrice(productUpdate.getPrice());
                    return productRepository.save(product);
                })
                .orElseThrow();
    }
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);

    }

}