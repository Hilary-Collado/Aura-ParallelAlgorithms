package com.hilary.ParallelAlg;

public class BubbleSort {

    public static void sort(int[] array) {
        int number = array.length;
        boolean swapped;

        for (int i = 0; i < number - 1; i++) {
            swapped = false;

            for (int j = 0; j < number - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}
