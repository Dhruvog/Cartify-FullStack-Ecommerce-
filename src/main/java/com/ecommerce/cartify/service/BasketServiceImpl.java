package com.ecommerce.cartify.service;

import com.ecommerce.cartify.entity.Basket;
import com.ecommerce.cartify.entity.BasketItem;
import com.ecommerce.cartify.model.BasketItemResponse;
import com.ecommerce.cartify.model.BasketResponse;
import com.ecommerce.cartify.repository.BasketRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BasketServiceImpl implements BasketService {
    private final BasketRepo basketRepo;
    public BasketServiceImpl(BasketRepo basketRepo) {
        this.basketRepo = basketRepo;
    }

    @Override
    public List<BasketResponse> getAllBaskets() {
        List<Basket> basketList = new ArrayList<>();
        basketRepo.findAll().forEach(basketList::add);

        List<BasketResponse> basketResponses = basketList.stream()
                .map(this::convertToBasketResponse)
                .collect(Collectors.toList());
        return basketResponses;
    }

    @Override
    public BasketResponse getBasketById(String basketId) {
        Optional<Basket> basketOptional = basketRepo.findById(basketId);
        if(basketOptional.isPresent()) {
            Basket basket = basketOptional.get();
            return convertToBasketResponse(basket);
        } else {
            throw new RuntimeException("Basket with id " + basketId + " not found");
        }
    }

    @Override
    public void deleteBasketById(String basketId) {
        basketRepo.deleteById(basketId);
    }

    @Override
    public BasketResponse createBasket(Basket basket) {
        Basket savedBasket = basketRepo.save(basket);
        return convertToBasketResponse(savedBasket);
    }

    private BasketResponse convertToBasketResponse(Basket basket) {
        if(basket == null){
            return null;
        }
        List<BasketItemResponse> itemResponses = basket.getItems().stream()
                .map(this::convertToBasketItemResponse)
                .collect(Collectors.toList());
        return BasketResponse.builder()
                .id(basket.getId())
                .items(itemResponses)
                .build();
    }

    private BasketItemResponse convertToBasketItemResponse(BasketItem basketItem) {
        return BasketItemResponse.builder()
                .id(basketItem.getId())
                .name(basketItem.getName())
                .description(basketItem.getDescription())
                .price(basketItem.getPrice())
                .imageUrl(basketItem.getImageUrl())
                .productBrand(basketItem.getProductBrand())
                .productType(basketItem.getProductType())
                .quantity(basketItem.getQuantity())
                .build();
    }
}
