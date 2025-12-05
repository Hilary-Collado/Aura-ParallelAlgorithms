package com.hilary.ParallelAlg;

import java.util.Random;

public class ArrayGenerator {
    public static int[] generateRandomArray(int size, int maxValue) {
        Random random = new Random();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(maxValue + 1);
        }

        return array;
    }
}
