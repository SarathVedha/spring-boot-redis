package com.vedha.service;

import java.util.Map;

public interface DemoService {

    String greetings(String name);

    Map<String, String> userDetails(String username, int age);

    Map<String, String> add(int input1, int input2);

    Map<String, String> sub(int input1, int input2);

    Map<String, String> multi(int input1, int input2);

    Map<String, String> divide(int input1, int input2);

    Map<String, String> oddEven(int input1);

    Map<String, String> evictRedis();

    Map<String, String> evictDefault();
}
