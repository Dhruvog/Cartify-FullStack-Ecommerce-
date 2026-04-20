package com.ecommerce.cartify.service;

import com.ecommerce.cartify.entity.Product;
import com.ecommerce.cartify.exceptions.ProductNotFoundException;
import com.ecommerce.cartify.model.ProductResponse;
import com.ecommerce.cartify.repository.ProductRepo;
import com.ecommerce.cartify.specification.ProductSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepo productRepo;

    public ProductServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public ProductResponse getProductById(Integer productId) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product doesn't exist"));
        ProductResponse productResponse = convertToProductResponse(product);
        return productResponse;
    }

    @Override
    public Page<ProductResponse> getProducts(Pageable pageable, Integer brandId, Integer typeId, String keyword){

        Specification<Product> spec = Specification
                .where(ProductSpecification.searchByName(keyword))
                .and(ProductSpecification.hasBrand(brandId))
                .and(ProductSpecification.hasType(typeId));

        return productRepo
                .findAll(spec, pageable)
                .map(this::convertToProductResponse);
    }

    private ProductResponse convertToProductResponse(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .imageUrl(product.getImageUrl())
                .productBrand(product.getBrand().getName())
                .productType(product.getType().getName())
                .build();
    }
}
