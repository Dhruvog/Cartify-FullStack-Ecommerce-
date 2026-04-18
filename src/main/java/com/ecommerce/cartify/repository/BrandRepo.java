package com.ecommerce.cartify.repository;

import com.ecommerce.cartify.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepo extends JpaRepository<Brand,Integer> {
}
