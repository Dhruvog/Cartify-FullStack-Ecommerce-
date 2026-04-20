package com.ecommerce.cartify.entity;

import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@RedisHash("Basket")
public class Basket {

    @Id
    private String id;
    private List<BasketItem> items = new ArrayList<>();

    @TimeToLive
    private Long ttl = 86400L;
    public Basket(String id){
        this.id = id;
    }
}
