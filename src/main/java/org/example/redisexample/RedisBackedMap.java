package org.example.redisexample;

import org.example.redisexample.RedisClient;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class RedisBackedMap implements Map<String, Integer> {

    private final RedisClient client;
    private final String prefix;

    public RedisBackedMap(RedisClient client, String prefix) {
        this.client = client;
        this.prefix = prefix;
    }

    private String key(String k) {
        return prefix + k;
    }

    @Override
    public Integer get(Object key) {
        if (!(key instanceof String k)) return null;
        String value = client.get(key(k));
        return value != null ? Integer.valueOf(value) : null;
    }

    @Override
    public Integer put(String key, Integer value) {
        Integer old = get(key);
        client.set(this.key(key), String.valueOf(value));
        return old;
    }

    @Override
    public Integer remove(Object key) {
        Integer old = get(key);
        if (key instanceof String k) {
            client.del(this.key(k));
        }
        return old;
    }

    @Override
    public boolean containsKey(Object key) {
        return get(key) != null;
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("clear not implemented yet");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("size not implemented yet");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("isEmpty not implemented yet");
    }

    @Override
    public boolean containsValue(Object value) {
        throw new UnsupportedOperationException("containsValue not implemented yet");
    }

    @Override
    public void putAll(Map<? extends String, ? extends Integer> m) {
        m.forEach(this::put);
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("keySet not implemented yet");
    }

    @Override
    public Collection<Integer> values() {
        throw new UnsupportedOperationException("values not implemented yet");
    }

    @Override
    public Set<Entry<String, Integer>> entrySet() {
        throw new UnsupportedOperationException("entrySet not implemented yet");
    }
}
