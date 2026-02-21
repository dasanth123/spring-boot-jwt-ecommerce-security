package com.example.demo.mappers;

import com.example.demo.dto.RequestDto.ProductDTO;
import com.example.demo.dto.ResponseDto.ProductResponseDto;
import com.example.demo.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface ProductsMapper {
ProductResponseDto toDto(Product product);
Product toEntity(ProductDTO dto);
}
