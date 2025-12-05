package com.hilary.ParallelAlg;

public class BinarySearch {
    public static int search(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int value = array[mid];

            if (value == target) {
                return mid;
            } else if (value < target) {
                low = mid + 1;   // aqui entonces empiezo a buscar en la mitad derecha
            } else {
                high = mid - 1;  //y si no lo encuentra entonces busco en la mitad izquierda
            }
        }

        return -1;
    }
}
