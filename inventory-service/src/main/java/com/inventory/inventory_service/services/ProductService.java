package com.inventory.inventory_service.services;

import com.inventory.inventory_service.dto.ProductDto;
import com.inventory.inventory_service.entites.ProductEntity;
import com.inventory.inventory_service.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;

    public List<ProductDto> getAllProducts(){
        log.info("inside getAllProducts");
        List<ProductEntity> allProducts = productRepository.findAll();
        return allProducts.stream().map(productEntity -> modelMapper.map(productEntity, ProductDto.class)).toList();
    }

    public ProductDto getProductById(Long id){
        log.info("inside getProductById");
        Optional<ProductEntity> product = productRepository.findById(id);
        return product.map(productEntity -> modelMapper.map(productEntity, ProductDto.class)).orElseThrow(()->new RuntimeException("Invalid Id"));
    }

}
