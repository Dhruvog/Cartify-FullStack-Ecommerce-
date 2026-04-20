package com.ecommerce.cartify.repository;

import com.ecommerce.cartify.entity.Basket;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BasketRepo extends CrudRepository<Basket, String> {
}
