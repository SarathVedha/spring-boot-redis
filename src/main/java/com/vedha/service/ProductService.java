package com.vedha.service;

import com.vedha.dto.ProductDTO;

import java.util.List;

public interface ProductService {

    ProductDTO addProduct(ProductDTO productDTO);

    ProductDTO getProduct(Long productId);

    ProductDTO updateProduct(Long productId, ProductDTO productDTO);

    List<ProductDTO> getAllProducts();

    int deleteProduct(Long productId);

    void removeProductCacheAll();
}
