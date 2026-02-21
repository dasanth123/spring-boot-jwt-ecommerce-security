package com.example.demo.service;

import com.example.demo.dto.RequestDto.ProductDTO;
import com.example.demo.dto.ResponseDto.ProductResponseDto;
import com.example.demo.entity.Product;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.ProductsMapper;
import com.example.demo.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class ProductServiceImpl implements  ProductService{
    @Autowired
    private ProductRepository repo;

    @Autowired
    private ProductsMapper productsMapper;

    @Override
    public ProductResponseDto addProduct(ProductDTO dto){
        Product product=productsMapper.toEntity(dto);
        Product product1=repo.save(product);
        return productsMapper.toDto(product1);

    }

    @Override
    public List<ProductResponseDto> getAllProducts(){
        List<Product> products=repo.findAll();
        return products
                .stream()
                .map(productsMapper::toDto).
                collect(Collectors.toList());

    }

    @Override
    public  void delete(Long id){
        repo.findById(id).orElseThrow(()->new ResourceNotFoundException("id"));
        repo.deleteById(id);

    }

    @Override
    public  ProductResponseDto update(Long id,ProductDTO dto){
        Product product=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("id"));
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        Product resp=repo.save(product);
        return  productsMapper.toDto(resp);
    }

}
