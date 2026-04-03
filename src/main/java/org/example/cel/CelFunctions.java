package org.example.cel;

import lombok.experimental.UtilityClass;

@UtilityClass
public class CelFunctions {
    public static boolean getBit(Object[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Expected 2 arguments");
        }
        if (args[0] instanceof Number value && args[1] instanceof Number position) {
            return ((value.longValue() >> position.intValue()) & 1) == 1;
        }
        throw new IllegalArgumentException("Expected number arguments");
    }
}
