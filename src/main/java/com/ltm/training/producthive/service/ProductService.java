package com.ltm.training.producthive.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.ltm.training.producthive.exception.ProductNotFoundException;
import com.ltm.training.producthive.model.Product;
import com.ltm.training.producthive.repository.ProductRepository;

import jakarta.validation.Valid;

/*
 * @Service annotation is a stereotype annotation that marks a class as a service layer component.
 * It's one of the core annotations used to structure your application and enable dependency injection.
 *
 * The @Service annotation tells Spring that the annotated class contains business logic.
 * It's typically where you'll implement the core functionality of your application,
 * such as calculations, data retrieval, or external API interactions.
 */

@Service
@Validated
@Transactional(readOnly = true)
public class ProductService {

private final ProductRepository productRepository;

//Constructor Injection of ProductRepository
public ProductService(ProductRepository productRepository) {
super();
this.productRepository = productRepository;
}

@Transactional
public Product saveProduct(@Valid Product p) {
        return productRepository.save(p); //save() is pre-defined method in JPA Repo
    }
 
    @Transactional(readOnly = true)
    public List<Product> listProducts() {
        return productRepository.findAll(); //findAll() is pre-defined method in JPA Repo
    }

    // Paginated variant - returns one page of products (page number, size, sort come from Pageable)
    public Page<Product> listProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
 
    // Optional return type is to handle Null Pointer Exception
    @Transactional(readOnly = true)
    public Optional<Product> getSingleProduct(long pid) {
        return productRepository.findById(pid);            //Invokes pre-defined method findById() of JPA repository
    }

    // Variant that throws ProductNotFoundException (404) instead of returning Optional
    public Product getSingleProductOrThrow(long productId) {
        return productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(productId));
    }
 
    @Transactional
    public void deleteProduct(long pid) {
        if (!productRepository.existsById(pid)) {
            throw new ProductNotFoundException(pid);
        }
        productRepository.deleteById(pid); //Invokes pre-defined method deleteById() of JPA repository
    }
    
    public List<Product> searchProductsByName(String name){
        return productRepository.findProductsByNameContainingIgnoreCase(name); //Invokes method with custom query
    }

    @Transactional
    public Product updateProduct(long productId, @Valid Product product) {
        Product existingProduct = getSingleProductOrThrow(productId);
        existingProduct.setName(product.getName());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setMadein(product.getMadein());
        existingProduct.setPrice(product.getPrice());
        return productRepository.save(existingProduct);
    }

    @Transactional
    public Product updateProductPrice(long productId, java.math.BigDecimal newPrice) {
        Product existingProduct = getSingleProductOrThrow(productId);
        existingProduct.setPrice(newPrice);
        return productRepository.save(existingProduct);
    }
}