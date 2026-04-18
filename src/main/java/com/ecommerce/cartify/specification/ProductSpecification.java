package com.ecommerce.cartify.specification;

import com.ecommerce.cartify.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> searchByName(String keyword){
        return (root, query, cb) -> {
            if(keyword==null || keyword.isEmpty()){
                return cb.conjunction();
            }
            return cb.like(
                    cb.lower(root.get("name")),
                    "%" + keyword.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Product> hasBrand(Integer brandId){
        return (root, query, cb) -> {
            if(brandId==null){
                return cb.conjunction();
            }
            return cb.equal(root.get("brand").get("id"), brandId);
        };
    }

    public static Specification<Product> hasType(Integer typeId){
        return (root, query, cb) ->  {
            if(typeId==null){
                return cb.conjunction();
            }
            return cb.equal(root.get("type").get("id"), typeId);
        };
    }

    public static Specification<Product> hasBrandAndType(Integer brandId, Integer typeId){
        return Specification.where(hasBrand(brandId))
                .and(hasType(typeId));
    }
}