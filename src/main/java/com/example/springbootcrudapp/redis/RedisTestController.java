package com.example.springbootcrudapp.redis;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class RedisTestController {

    private final StringRedisTemplate redisTemplate;

    public RedisTestController(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @GetMapping("/set")
    public String setValue(
            @RequestParam String key,
            @RequestParam String value) {

        redisTemplate.opsForValue().set(key, value);

        return "Value saved in Redis successfully!";
    }

    @GetMapping("/get")
    public String getValue(@RequestParam String key) {

        String value = redisTemplate.opsForValue().get(key);

        if (value == null) {
            return "Key not found in Redis!";
        }

        return "Value: " + value;
    }
}