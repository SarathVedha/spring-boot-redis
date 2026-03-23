package com.vedha.controller;

import com.vedha.dto.ProductDTO;
import com.vedha.service.ProductRedisHashService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/product")
@RequiredArgsConstructor
@Tag(name = "ProductRedisHashController", description = "Product Redis Api's")
public class ProductRedisHashController {

    private final ProductRedisHashService productRedisHashService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO addProduct(@RequestBody ProductDTO product) {

        return productRedisHashService.addProduct(product);
    }

    @GetMapping("get")
    @ResponseStatus(HttpStatus.OK)
    public ProductDTO getProduct(@RequestParam Long productId) {

        return productRedisHashService.getProduct(productId);
    }

    @DeleteMapping("/remove")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public long removeProduct(@RequestParam Long productId) {

        return productRedisHashService.deleteProduct(productId);
    }

    @GetMapping("exist")
    @ResponseStatus(HttpStatus.OK)
    public boolean isExists(Long productId) {

        return productRedisHashService.isExists(productId);
    }

    @GetMapping("all")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductDTO> getAllProducts() {

        return productRedisHashService.getAllProducts();
    }

    @GetMapping("count")
    @ResponseStatus(HttpStatus.OK)
    public long countOfAllProducts() {

        return productRedisHashService.countOfAllProducts();
    }
}
