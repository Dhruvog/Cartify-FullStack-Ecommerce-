package com.ecommerce.cartify.service;

import com.ecommerce.cartify.entity.Brand;
import com.ecommerce.cartify.model.BrandResponse;
import com.ecommerce.cartify.repository.BrandRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BrandServiceImpl implements BrandService {
    private final BrandRepo brandRepo;

    public BrandServiceImpl(BrandRepo brandRepo) {
        this.brandRepo = brandRepo;
    }

    @Override
    public List<BrandResponse> getAllBrands() {
        List<Brand> brandList = brandRepo.findAll();
        List<BrandResponse> brandResponses = brandList.stream()
                .map(this::convertToBrandResponse)
                .collect(Collectors.toList());
        return brandResponses;
    }

    private BrandResponse convertToBrandResponse(Brand brand) {
        return BrandResponse.builder()
                .id(brand.getId())
                .name(brand.getName())
                .build();
    }
}
