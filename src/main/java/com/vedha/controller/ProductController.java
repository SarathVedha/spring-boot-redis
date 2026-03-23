package com.vedha.controller;

import com.vedha.dto.ProductDTO;
import com.vedha.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
@Tag(name = "ProductController", description = "Product Api's")
public class ProductController {

    private final ProductService productService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO addProduct(@RequestBody ProductDTO product) {

        return productService.addProduct(product);
    }

    @GetMapping("get")
    @ResponseStatus(HttpStatus.OK)
    public ProductDTO getProduct(@RequestParam Long productId) {

        return productService.getProduct(productId);
    }

    @PutMapping("update")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ProductDTO updateProduct(@RequestParam("productId") Long productId, @RequestBody ProductDTO product) {

        return productService.updateProduct(productId, product);
    }

    @GetMapping("all")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductDTO> getAllProducts() {

        return productService.getAllProducts();
    }


    @DeleteMapping("/remove")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public int removeProduct(@RequestParam Long productId) {

        productService.removeProductCacheAll();
        return productService.deleteProduct(productId);
    }
}
