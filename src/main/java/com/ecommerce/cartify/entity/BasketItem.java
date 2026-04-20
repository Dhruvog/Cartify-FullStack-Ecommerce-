package com.ecommerce.cartify.entity;

import jakarta.persistence.Id;
import lombok.Data;
import java.io.Serializable;

@Data
public class BasketItem implements Serializable {
    @Id
    private Integer id;
    private String name;
    private String description;
    private Long price;
    private String imageUrl;
    private String productBrand;
    private String productType;
    private Integer quantity;
}
