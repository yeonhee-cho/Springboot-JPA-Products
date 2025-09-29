package com.example.demoTESTproject.repository;

import com.example.demoTESTproject.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepository extends JpaRepository<Products, Integer> {
    // Jpa 에서 기본적으로 작성한 select insert update delete를 사용
}
