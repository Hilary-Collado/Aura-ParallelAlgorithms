package com.hilary.ParallelAlg;

public class InsertionSort {
    public static void sort(int[] array) {
        int number = array.length;

        for (int i = 1; i < number; i++) {
            int key = array[i];   // elemento actual que queremos insertar
            int j = i - 1;

            // Mover elementos mayores que key una posición hacia la derecha
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j = j - 1;
            }

            // Insertar la key en la posición correcta
            array[j + 1] = key;
        }
    }
}
