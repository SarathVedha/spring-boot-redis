package com.vedha.controller;

import com.vedha.dto.ProductDTO;
import com.vedha.service.ProductRedisSetService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v4/product")
@RequiredArgsConstructor
@Tag(name = "ProductRedisSetController", description = "Product Redis Api's")
public class ProductRedisSetController {

    private final ProductRedisSetService productRedisSetService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO addProduct(@RequestBody ProductDTO product) {

        return productRedisSetService.addProduct(product);
    }

    @PostMapping("exist")
    @ResponseStatus(HttpStatus.OK)
    public boolean isExists(@RequestBody ProductDTO productDTO) {

        return productRedisSetService.isExists(productDTO);
    }

    @GetMapping("count")
    @ResponseStatus(HttpStatus.OK)
    public long countOfAllProducts() {

        return productRedisSetService.countOfAllProducts();
    }
}
