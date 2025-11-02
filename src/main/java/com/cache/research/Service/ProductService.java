package com.cache.research.Service;

import com.cache.research.Entity.HighProduct;
import com.cache.research.Entity.LowProduct;
import com.cache.research.Entity.Product;

import java.util.List;

public interface ProductService {
    public List<Product> getProducts();

    Product getProductById(int id);

    List<Product> getProductsByCategory(String category);
}
