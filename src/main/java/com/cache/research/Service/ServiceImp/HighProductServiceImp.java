package com.cache.research.Service.ServiceImp;

import com.cache.research.Entity.HighProduct;
import com.cache.research.Repository.HighProductRepository;
import com.cache.research.Service.HighProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HighProductServiceImp implements HighProductService {
    private final HighProductRepository highProductRepository;

    @Override
    @Cacheable("high_allProducts")
    public List<HighProduct> getHighProducts() {
        System.out.println("Fetching all products from DB...");
        return highProductRepository.findAll();
    }

    @Override
    @Cacheable(value = "high_productById", key = "#id")
    public HighProduct getProductById(int id) {
        System.out.println("Fetching id products from DB...");
        return highProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    @Cacheable(value = "high_productsByCategory", key = "#category")
    public List<HighProduct> getProductsByCategory(String category) {
        System.out.println("Fetching category products from DB...");
        return highProductRepository.findByCategory(category);
    }
}
