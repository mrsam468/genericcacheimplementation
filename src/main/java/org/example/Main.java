package org.example;

import cachimplementation.Cache;
import exception.KeyDoesNotExistException;
import exception.MapSizeExceededException;

public class Main {
    static void main() throws MapSizeExceededException, KeyDoesNotExistException {
        Cache<String,Integer> cache = new Cache<>();
        cache.addValuesToCache("john",3);
        cache.retrieveValue("john");
    }
}
