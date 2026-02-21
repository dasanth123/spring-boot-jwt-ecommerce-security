package com.example.demo.service;

import com.example.demo.dto.RequestDto.ProductDTO;
import com.example.demo.dto.ResponseDto.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto addProduct(ProductDTO dto);
    List<ProductResponseDto> getAllProducts();
    void delete(Long id);
    ProductResponseDto update(Long id,ProductDTO dto);
}
