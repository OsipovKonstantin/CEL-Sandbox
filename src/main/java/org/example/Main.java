package org.example;

import dev.cel.common.CelValidationException;
import dev.cel.runtime.CelEvaluationException;
import org.example.cel.CelEngine;

import java.util.Arrays;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws CelEvaluationException, CelValidationException {
        var currentValue = 2043380;
        System.out.println(currentValue + " (" + Integer.toBinaryString(currentValue) + ") первоначальное число");

        String firstExpression = "getBit(_value, 4)";
        System.out.println("получаем 4-ый бит справа -> " + firstExpression + " -> " + useExpression(firstExpression, currentValue));
        String secondExpression = "_value / 4";
        long secondResult = (long) useExpression(secondExpression, currentValue);
        System.out.println("смещаем на 2 бита вправо -> " + secondExpression + " -> "
                + secondResult + " (" + Long.toBinaryString(secondResult) + ")");

        String thirdExpression = "_value % 8";
        long thirdResult = (long) useExpression(thirdExpression, currentValue);
        System.out.println("оставляем правые 3 бита -> " + thirdExpression + " -> "
                + thirdResult + " (" + Long.toBinaryString(thirdResult) + ")");

        String fourthExpression = "_value / 4 % 8";
        long fourthResult = (long) useExpression(fourthExpression, currentValue);
        System.out.println("смещаем на 2 бита вправо и оставляем правые 3 бита -> " + fourthExpression + " -> "
                + fourthResult + " (" + Long.toBinaryString(fourthResult) + ")");

        String bitsWindow = "2-4";
        String fifthExpression = prepareExpression(bitsWindow);
        long fifthResult = (long) useExpression(fifthExpression, currentValue);
        System.out.println("биты " + bitsWindow + " -> " + fifthExpression + " -> " +
                + fifthResult + " (" + Long.toBinaryString(fifthResult) + ")");
    }

    private static String prepareExpression(String window) throws CelValidationException,
            CelEvaluationException {
        int[] bits = Arrays.stream(window.split("-")).mapToInt(Integer::valueOf).toArray();
        int startBit = Math.min(bits[0], bits[1]);
        int endBit = Math.max(bits[0], bits[1]);
        return String.format("_value / %d %% %d", (long) Math.pow(2, startBit),
                (long) Math.pow(2, endBit - startBit + 1));
    }

    public static Object useExpression(String expression, int currentValue) throws CelEvaluationException, CelValidationException {
        var program = CelEngine.prepareProgram(expression);
        return program.eval(Map.of("_value", currentValue));
    }
}