package com.cache.research.Repository;

import com.cache.research.Entity.HighProduct;
import com.cache.research.Entity.LowProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HighProductRepository extends JpaRepository<HighProduct, Integer> {
    List<HighProduct> findByCategory(String category);
}
