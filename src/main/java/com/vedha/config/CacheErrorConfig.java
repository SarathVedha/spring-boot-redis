package com.vedha.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.annotation.CachingConfigurer;
import org.springframework.cache.interceptor.CacheErrorHandler;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class CacheErrorConfig implements CachingConfigurer {

    // errorHandler to a custom error handle to proceed to method call if redis is down.
    @Override // Need the override keyword
    public CacheErrorHandler errorHandler() {

        return new CacheErrorHandler() {

            /**
             * Handles exceptions thrown when trying to retrieve a value from the cache (e.g., during @Cacheable).
             * If an error occurs here, the original method annotated with @Cacheable will be executed,
             * effectively falling back to the database.
             */
            @Override
            public void handleCacheGetError(RuntimeException exception, Cache cache, Object key) {

                log.warn("Cache 'get' operation failed for key '{}' in cache '{}'. Falling back to database. Error: {}",
                        key, cache.getName(), exception.getMessage());
                // By not re-throwing the exception here, Spring will proceed to execute the
                // method annotated with @Cacheable, thus fetching data from the DB.
            }

            /**
             * Handles exceptions thrown when trying to put a value into the cache (e.g., during @CachePut).
             */
            @Override
            public void handleCachePutError(RuntimeException exception, Cache cache, Object key, Object value) {

                log.error("Cache 'put' operation failed for key '{}' in cache '{}'. Data written to DB but not cached. Error: {}",
                        key, cache.getName(), exception.getMessage());
            }

            /**
             * Handles exceptions thrown when trying to evict a value from the cache (e.g., during @CacheEvict).
             */
            @Override
            public void handleCacheEvictError(RuntimeException exception, Cache cache, Object key) {

                log.error("Cache 'evict' operation failed for key '{}' in cache '{}'. Error: {}",
                        key, cache.getName(), exception.getMessage());
            }

            /**
             * Handles exceptions thrown when trying to clear a cache (e.g., during @CacheEvict(allEntries=true)).
             */
            @Override
            public void handleCacheClearError(RuntimeException exception, Cache cache) {

                log.error("Cache 'clear' operation failed for cache '{}'. Error: {}",
                        cache.getName(), exception.getMessage());
            }
        };
    }
}
