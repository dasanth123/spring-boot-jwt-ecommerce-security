package com.example.demo.controller;

import com.example.demo.dto.RequestDto.ProductDTO;
import com.example.demo.dto.ResponseDto.ProductResponseDto;
import com.example.demo.entity.Product;
import com.example.demo.enums.RestApiStatusCodes;

import com.example.demo.service.ProductService;
import com.example.demo.utils.Endpointbundle;
import com.example.demo.utils.ResponseWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(Endpointbundle.PRODUCTS)
@RequiredArgsConstructor

public class ProductController {
    private final ProductService service;

    @PostMapping
    public ResponseEntity<ResponseWrapper<ProductResponseDto>> add(@RequestBody ProductDTO dto){
        ProductResponseDto res= service.addProduct(dto);
        return  ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiStatusCodes.SUCCESS.getCode(),
                RestApiStatusCodes.SUCCESS.getMessage(),
                res
        ));
    }

    @GetMapping
    public ResponseEntity<ResponseWrapper<List<ProductResponseDto>>> all(){
        List<ProductResponseDto> response=service.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                    RestApiStatusCodes.RETRIEVED_SUCCESS.getCode(),
                RestApiStatusCodes.RETRIEVED_SUCCESS.getMessage(),
                response
        ));
    }

    @DeleteMapping(Endpointbundle.ID)
    public ResponseEntity<ResponseWrapper<String>> delete(@PathVariable Long id){
        service.delete(id);
        return  ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiStatusCodes.DELETED.getCode(),
                "Product deleted successfully",
                null
        ));
    }
    @PutMapping(Endpointbundle.ID)
    public ResponseEntity<ResponseWrapper<ProductResponseDto>> update(@PathVariable Long id,@RequestBody ProductDTO dto){

        ProductResponseDto res=service.update(id,dto);
        return  ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiStatusCodes.DELETED.getCode(),
                "Product updated successfully",
                res

        ));
    }
}
