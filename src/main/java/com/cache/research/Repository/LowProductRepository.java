package com.cache.research.Repository;

import com.cache.research.Entity.LowProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LowProductRepository extends JpaRepository<LowProduct, Integer> {
    List<LowProduct> findByCategory(String category);
}
