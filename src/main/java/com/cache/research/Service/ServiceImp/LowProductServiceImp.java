package com.cache.research.Service.ServiceImp;

import com.cache.research.Entity.LowProduct;
import com.cache.research.Entity.Product;
import com.cache.research.Repository.LowProductRepository;
import com.cache.research.Service.LowProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LowProductServiceImp implements LowProductService {
    private final LowProductRepository lowProductRepository;

    @Override
    @Cacheable("low_allProducts")
    public List<LowProduct> getLowProducts() {
        System.out.println("Fetching all products from DB...");
        return lowProductRepository.findAll();
    }

    @Override
    @Cacheable(value = "low_productById", key = "#id")
    public LowProduct getProductById(int id) {
        System.out.println("Fetching id products from DB...");
        return lowProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    @Cacheable(value = "low_productsByCategory", key = "#category")
    public List<LowProduct> getProductsByCategory(String category) {
        System.out.println("Fetching category products from DB...");
        return lowProductRepository.findByCategory(category);
    }
}
