package com.vedha.service;

import com.vedha.dto.ProductDTO;
import com.vedha.entity.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductRedisHashService {

    private final ModelMapper modelMapper;

    private final RedisTemplate<String, Object> redisTemplate;

    // Redis Hashing datatype for use cache manually, for using as NO-SQL DB don't set TTL
    public ProductDTO addProduct(ProductDTO productDTO) {

        productDTO.setId(RandomGenerator.getDefault().nextLong(1, 100));

        redisTemplate.opsForHash().put("PRODUCTS:HASH", String.valueOf(productDTO.getId()), modelMapper.map(productDTO, Product.class));
        redisTemplate.opsForHash().expire("PRODUCTS:HASH", Duration.ofMinutes(2), List.of(String.valueOf(productDTO.getId())));

        redisTemplate.expire("PRODUCTS:HASH", Duration.ofMinutes(10));

        return productDTO;
    }

    public ProductDTO getProduct(Long productId) {

        return modelMapper.map(redisTemplate.opsForHash().get("PRODUCTS:HASH", String.valueOf(productId)), ProductDTO.class);
    }

    public long deleteProduct(Long productId) {

        return redisTemplate.opsForHash().delete("PRODUCTS:HASH", String.valueOf(productId));
    }

    public boolean isExists(Long productId) {

        return redisTemplate.opsForHash().hasKey("PRODUCTS:HASH", String.valueOf(productId));
    }

    public List<ProductDTO> getAllProducts() {

        return redisTemplate.opsForHash().values("PRODUCTS:HASH")
                .stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    public long countOfAllProducts() {

        return redisTemplate.opsForHash().size("PRODUCTS:HASH");
    }
}
