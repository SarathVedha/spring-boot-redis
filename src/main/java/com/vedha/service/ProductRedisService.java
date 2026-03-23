package com.vedha.service;

import com.vedha.dto.ProductDTO;
import com.vedha.entity.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.random.RandomGenerator;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductRedisService {

    private final ModelMapper modelMapper;

    private final RedisTemplate<String, Object> redisTemplate;

    // Redis basic string key-value datatype for use cache manually, for using as NOSQL DB don't set TTL
    public ProductDTO addProduct(ProductDTO productDTO) {

        productDTO.setId(RandomGenerator.getDefault().nextLong(1, 100));
        redisTemplate.opsForValue().set(String.join(":", "PRODUCTS", String.valueOf(productDTO.getId())), modelMapper.map(productDTO, Product.class), Duration.ofMinutes(2));
        return productDTO;
    }

    public ProductDTO getProduct(Long productId) {

        return modelMapper.map(redisTemplate.opsForValue().get(String.join(":", "PRODUCTS", String.valueOf(productId))), ProductDTO.class);
    }

    public int deleteProduct(Long productId) {

        boolean delete = redisTemplate.delete(String.join(":", "PRODUCTS", String.valueOf(productId)));
        log.info("delete {} ", delete);
        return delete ? 1 : 0;
    }
}
