package com.cache.research.Service;

import com.cache.research.Entity.LowProduct;
import com.cache.research.Entity.Product;

import java.util.List;
import java.util.Optional;

public interface LowProductService {
    List<LowProduct> getLowProducts();
    LowProduct getProductById(int id);

    List<LowProduct> getProductsByCategory(String category);
}
