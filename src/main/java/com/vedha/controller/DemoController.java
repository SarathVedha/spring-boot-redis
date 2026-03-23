package com.vedha.controller;

import com.vedha.service.DemoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/demo")
@RequiredArgsConstructor
@Tag(name = "DemoCacheController", description = "Demo Caches")
public class DemoController {

    private final DemoService demoService;

    @GetMapping("greetings")
    @ResponseStatus(HttpStatus.OK)
    public String greetings(@RequestParam("name") String name) {

        return demoService.greetings(name);
    }

    @GetMapping("user")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> user(@RequestParam("username") String username, @RequestParam("age") int age) {

        return demoService.userDetails(username, age);
    }

    @GetMapping("add")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> add(@RequestParam("input1") int input1, @RequestParam("input2") int input2) {

        return demoService.add(input1, input2);
    }

    @GetMapping("sub")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> sub(@RequestParam("input1") int input1, @RequestParam("input2") int input2) {

        return demoService.sub(input1, input2);
    }

    @GetMapping("multi")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> multi(@RequestParam("input1") int input1, @RequestParam("input2") int input2) {

        return demoService.multi(input1, input2);
    }

    @GetMapping("divide")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> divide(@RequestParam("input1") int input1, @RequestParam("input2") int input2) {

        return demoService.divide(input1, input2);
    }

    @GetMapping("oddEven")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> oddEven(@RequestParam("input1") int input1) {

        return demoService.oddEven(input1);
    }

    @GetMapping("evict")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> evict() {

        Map<String, String> evict = new HashMap<>();
        evict.putAll(demoService.evictRedis());
        evict.putAll(demoService.evictDefault());

        return evict;
    }

}

