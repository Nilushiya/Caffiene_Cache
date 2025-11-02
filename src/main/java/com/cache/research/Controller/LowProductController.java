package com.cache.research.Controller;

import com.cache.research.Entity.LowProduct;
import com.cache.research.Service.LowProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lowCaffeine")
@RequiredArgsConstructor
public class LowProductController {
    private final LowProductService lowProductService;

    @GetMapping
    public List<LowProduct> getLowProducts(){
        return lowProductService.getLowProducts();
    }

    @GetMapping("/id/{id}")
    public LowProduct getProductDirect(@PathVariable int id) {
        return lowProductService.getProductById(id);
    }

    @GetMapping("/category/{category}")
    public List<LowProduct> getProductsByCategoryDirect(@PathVariable String category) {
        return lowProductService.getProductsByCategory(category);
    }
}
