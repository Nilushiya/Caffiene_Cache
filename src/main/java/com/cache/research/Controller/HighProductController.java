package com.cache.research.Controller;

import com.cache.research.Entity.HighProduct;
import com.cache.research.Entity.Product;
import com.cache.research.Service.HighProductService;
import com.cache.research.Service.LowProductService;
import com.cache.research.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/highCaffeine")
@RequiredArgsConstructor
public class HighProductController {
    private final HighProductService highProductService;

    @GetMapping
    public List<HighProduct> getHighProduct(){
        return highProductService.getHighProducts();
    }

    @GetMapping("/id/{id}")
    public HighProduct getProductDirect(@PathVariable int id) {
        return highProductService.getProductById(id);
    }

    @GetMapping("/category/{category}")
    public List<HighProduct> getProductsByCategoryDirect(@PathVariable String category) {
        return highProductService.getProductsByCategory(category);
    }

}
