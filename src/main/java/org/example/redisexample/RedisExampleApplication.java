package org.example.redisexample;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Map;

@SpringBootApplication
public class RedisExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisExampleApplication.class, args);

    }

    @Bean
    CommandLineRunner demo(RedisClient client) {
        return args -> {
            Map<String, Integer> map = new RedisBackedMap(client, "demo:map:");
            map.put("a", 12);
            map.put("b", 22);
            System.out.println("a = " + map.get("a"));
            System.out.println("b = " + map.get("b"));
        };
    }

}
