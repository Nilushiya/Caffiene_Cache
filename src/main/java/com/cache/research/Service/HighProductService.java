package com.cache.research.Service;

import com.cache.research.Entity.HighProduct;

import java.util.List;

public interface HighProductService {
    List<HighProduct> getHighProducts();

    HighProduct getProductById(int id);

    List<HighProduct> getProductsByCategory(String category);
}
