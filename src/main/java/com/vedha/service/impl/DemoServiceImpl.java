package com.vedha.service.impl;

import com.vedha.service.DemoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@CacheConfig(cacheNames = "DEFAULT_CACHE", keyGenerator = "customRedisKeyGenerator", cacheManager = "redisCacheManager")
public class DemoServiceImpl implements DemoService {

    // Spring Boot's caching abstraction uses keys to uniquely identify cached entries.
    // By default, Spring's SimpleKeyGenerator generates keys based on the method parameters.
    // However, you can customize key generation using SpEL (Spring Expression Language) or by providing a custom KeyGenerator.
    @Cacheable(value = "GREETINGS_CACHE", key = "#name") // # and method argument name
    public String greetings(String name) {

        log.warn("greetings called: {}", name);
        return "Hello, " + name;
    }

    // Custom key generator
    @Cacheable(value = "USERS_CACHE", keyGenerator = "customRedisKeyGenerator")
    public Map<String, String> userDetails(String username, int age) {

        log.warn("userDetails called: {}", username);
        return new HashMap<>(Map.of("username", username, "age", String.valueOf(age)));
    }

    /**
     * Note: Key need to start with #.
     * When you use SpEL expressions for the key in @CachePut..., you have access to various elements related to the method execution:
     * a0, a1, a2, ... (or p0, p1, p2, ...): Method Arguments
     * These refer to the arguments passed to the annotated method.
     * a0 (or p0) refers to the first argument of the method.
     * a1 (or p1) refers to the second argument, and so on.
     * The a and p prefixes are interchangeable for referring to arguments. p stands for "parameter."
     * #root.args[0], #root.args[1], ...: Alternative for Method Arguments
     * This is another way to access method arguments, providing a bit more verbosity but the same functionality. #root.args[0] is equivalent to a0 or p0.
     * #result: The Method's Return Value.
     */
    // Passing method arguments as #a0...#a10, using redisCacheManager
    @Cacheable(value = "ADD_CACHE", key = "#a0 + '-' + #a1", cacheManager = "redisCacheManager")
    public Map<String, String> add(int input1, int input2) {

        log.warn("add called: {}", input1);
        return new HashMap<>(Map.of("input1", String.valueOf(input1), "input2", String.valueOf(input2), "result", String.valueOf(input1 + input2)));
    }

    // Passing as arguments as #a0...#a10 using simple defaultCacheManager
    @Cacheable(value = "SUB_CACHE", key = "#p0 + '-' + #p1", cacheManager = "defaultCacheManager")
    public Map<String, String> sub(int input1, int input2) {

        log.warn("sub called: {}", input1);
        return new HashMap<>(Map.of("input1", String.valueOf(input1), "input2", String.valueOf(input2), "result", String.valueOf(input1 - input2)));
    }

    @Cacheable(value = "MULTI_CACHE", key = "#root.methodName + '-' + #root.args[0] + '-' + #root.args[1]")
    public Map<String, String> multi(int input1, int input2) {

        log.warn("multi called: {}", input1);
        return new HashMap<>(Map.of("input1", String.valueOf(input1), "input2", String.valueOf(input2), "result", String.valueOf(input1 * input2)));
    }

    @Cacheable(value = "DIVIDE_CACHE", key = "#input1+ ':' + #input2", cacheManager = "defaultCacheManager")
    public Map<String, String> divide(int input1, int input2) {

        log.warn("divide called: {}", input1);
        return new HashMap<>(Map.of("input1", String.valueOf(input1), "input2", String.valueOf(input2), "result", String.valueOf(input1 / input2)));
    }

    // Note Always stores in redis and also called method
    @CachePut(value = "ODD_EVEN_CACHE", key = "#result.get('input1')")
    public Map<String, String> oddEven(int input1) {

        log.warn("oddEven called: {}", input1);
        return new HashMap<>(Map.of("input1", String.valueOf(input1), "result", (input1 & 1) == 0 ? "even" : "odd"));
    }

    @CacheEvict(value = {"ADD_CACHE", "MULTI_CACHE", "ODD_EVEN_CACHE"}, cacheManager = "redisCacheManager", allEntries = true)
    public Map<String, String> evictRedis() {

        log.warn("evictRedis");
        return Map.of("result", "evictRedis");
    }

    @CacheEvict(value = {"SUB_CACHE", "DIVIDE_CACHE"}, cacheManager = "defaultCacheManager", allEntries = true)
    public Map<String, String> evictDefault() {

        log.warn("evictDefault");
        return Map.of("result", "evictDefault");
    }
}
