package com.cache.research.Service.ServiceImp;

import com.cache.research.Entity.HighProduct;
import com.cache.research.Entity.LowProduct;
import com.cache.research.Entity.Product;
import com.cache.research.Repository.HighProductRepository;
import com.cache.research.Repository.LowProductRepository;
import com.cache.research.Repository.ProductRepository;
import com.cache.research.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {
    private final ProductRepository productRepository;


    @Override
    @Cacheable("allProducts")
    public List<Product> getProducts() {
        System.out.println("Fetching all products from DB...");
        return productRepository.findAll();
    }

    @Override
    @Cacheable(value = "productById", key = "#id")
    public Product getProductById(int id) {
        System.out.println("Fetching id products from DB...");
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    @Cacheable(value = "productsByCategory", key = "#category")
    public List<Product> getProductsByCategory(String category) {
        System.out.println("Fetching category products from DB...");
        return productRepository.findByCategory(category);
    }
}
