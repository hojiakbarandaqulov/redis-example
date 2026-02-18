package org.example.redisexample;

public interface RedisClient {
    void set(String key, String value);

    String get(String key);

    void del(String key);
}
