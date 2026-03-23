package com.vedha.config;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

@Slf4j
@Aspect
@Component
public class AppProxy {

    @Around("execution(* com.vedha.controller.*.*(..)) || execution(* com.vedha.service.*.*(..))")
    public Object logMethodCall(ProceedingJoinPoint joinPoint) {

        return logMethod(joinPoint);
    }

    @Around("execution(* com.vedha.repository.*.*(..))")
    public Object logRepoMethodCall(ProceedingJoinPoint joinPoint) {

        return logMethod(joinPoint);
    }

    @SneakyThrows
    private Object logMethod(ProceedingJoinPoint joinPoint) {

        log.info("method: {} arguments: {}", joinPoint.getSignature().toShortString(), joinPoint.getArgs());

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        Object result = joinPoint.proceed();
        stopWatch.stop();

        log.info("method: {} returned: {} time: {}ms", joinPoint.getSignature().toShortString(), result, stopWatch.lastTaskInfo().getTimeMillis());
        return result;
    }

}
