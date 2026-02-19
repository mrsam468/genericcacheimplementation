package cachimplementation;

import exception.KeyDoesNotExistException;
import exception.MapSizeExceededException;
import exception.ValueDoesNotExistException;

import java.util.HashMap;
import java.util.Map;

public class Cache<K, V> {
    private final Map<K, V> store = new HashMap<>();

    public void addValuesToCache(K k, V v) throws MapSizeExceededException {
        if (store.size() == 20) {
            throw new MapSizeExceededException("you have exceeded the map size");
        }
        store.put(k, v);
    }

    public void removeEntries(K k, V v) throws KeyDoesNotExistException, ValueDoesNotExistException {
        if (!store.containsKey(k)) {
            throw new KeyDoesNotExistException("the key you just entered is incorrect");
        } else if (!store.containsValue(v)) {
            throw new ValueDoesNotExistException("the value you just entered is incorrect");
        }
        store.remove(k, v);
    }

    public V retrieveValue(K k) throws KeyDoesNotExistException {
        if (!store.containsKey(k)) {
            throw new KeyDoesNotExistException("invalid key");
        }
        return store.get(k);
    }

    public Map<K, V> cacheValue() {
        return store;
    }

}
