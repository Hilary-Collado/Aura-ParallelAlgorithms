package com.hilary.ParallelAlg;
import java.util.Random;

public class SearchValueGenerator {
    public static int pickValueInside(int[] array) {
        Random random = new Random();
        int index = random.nextInt(array.length);
        return array[index];
    }

    /**
     * Devuelve un valor garantizado que NO está en el arreglo.
     */
    public static int pickValueOutside(int[] array) {
        Random random = new Random();

        int value;
        boolean exists;

        do {
            value = random.nextInt(2000000); // rango alto para evitar colisión
            exists = false;

            for (int x : array) {
                if (x == value) {
                    exists = true;
                    break;
                }
            }
        } while (exists);

        return value;
    }
}
