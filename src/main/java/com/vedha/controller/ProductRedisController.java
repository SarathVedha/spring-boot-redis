package com.vedha.controller;

import com.vedha.dto.ProductDTO;
import com.vedha.service.ProductRedisService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/product")
@RequiredArgsConstructor
@Tag(name = "ProductRedisController", description = "Product Redis API's")
public class ProductRedisController {

    private final ProductRedisService productRedisService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO addProduct(@RequestBody ProductDTO product) {

        return productRedisService.addProduct(product);
    }

    @GetMapping("get")
    @ResponseStatus(HttpStatus.OK)
    public ProductDTO getProduct(@RequestParam Long productId) {

        return productRedisService.getProduct(productId);
    }

    @DeleteMapping("/remove")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public int removeProduct(@RequestParam Long productId) {

        return productRedisService.deleteProduct(productId);
    }
}
