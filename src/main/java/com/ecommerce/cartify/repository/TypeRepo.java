package com.ecommerce.cartify.repository;

import com.ecommerce.cartify.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeRepo extends JpaRepository<Type,Integer> {
}
