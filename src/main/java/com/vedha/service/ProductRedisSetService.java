package com.vedha.service;

import com.vedha.dto.ProductDTO;
import com.vedha.entity.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import java.util.random.RandomGenerator;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductRedisSetService {

    private final ModelMapper modelMapper;

    private final RedisTemplate<String, Object> redisTemplate;

    public ProductDTO addProduct(ProductDTO productDTO) {

        productDTO.setId(RandomGenerator.getDefault().nextLong(1, 100));
        Long add = redisTemplate.opsForSet().add("PRODUCTS:SET", modelMapper.map(productDTO, Product.class));
        redisTemplate.expire("PRODUCTS:SET", 30, TimeUnit.MINUTES);
        log.info("add product:{}", add);

        return productDTO;
    }

    public boolean isExists(ProductDTO productDTO) {

        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember("PRODUCTS:SET", modelMapper.map(productDTO, Product.class)));
    }

    public Long countOfAllProducts() {

        return redisTemplate.opsForSet().size("PRODUCTS:SET");
    }
}
