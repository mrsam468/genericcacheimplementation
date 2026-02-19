package cachimplementation;

import exception.KeyDoesNotExistException;
import exception.MapSizeExceededException;
import exception.ValueDoesNotExistException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CacheTest {
    Cache<String, Integer> cache;

    @BeforeEach
    void init() throws MapSizeExceededException {
        cache = new Cache<>();
        cache.addValuesToCache("david", 3);
        cache.addValuesToCache("john", 3);
    }

    @Test
    void addValuesToCache() throws MapSizeExceededException {
//        Given
//        when
        cache.addValuesToCache("daniel", 2);
        cache.addValuesToCache("favour", 3);
//        then
        assertEquals(4, cache.cacheValue().size());
    }


    @Test
    void removeEntries() throws ValueDoesNotExistException, KeyDoesNotExistException {
//        Given

//        When
        cache.removeEntries("david", 3);
//        Then
        assertEquals(1, cache.cacheValue().size());
    }


    @Test
    void retrivewValue() throws KeyDoesNotExistException {
//        Given
//        When
        Integer value = cache.retrieveValue("david");
//        then
        assertEquals(3, value);
    }

    @Test
    void cacheValue() {
//        Given

//        When

//        then
        assertEquals(2, cache.cacheValue().size());
    }

}