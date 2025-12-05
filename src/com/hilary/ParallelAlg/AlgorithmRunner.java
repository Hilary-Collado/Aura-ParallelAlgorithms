package com.hilary.ParallelAlg;

public class AlgorithmRunner implements Runnable {

    private final String name;
    private final String type;
    private final int[] baseArray;
    private final int searchValue;
    private AlgorithmResult result;

    public AlgorithmRunner(String name, String type, int[] baseArray, int searchValue) {
        this.name = name;
        this.type = type;
        this.baseArray = baseArray;
        this.searchValue = searchValue;
    }

    public AlgorithmResult getResult() {
        return result;
    }

    @Override
    public void run() {
        int[] workingArray;

        // Para ordenamiento clonamos, para búsqueda podemos usar directo
        if ("ordenamiento".equalsIgnoreCase(type)) {
            workingArray = baseArray.clone();
        } else {
            workingArray = baseArray; // ya viene ordenado en el caso de las búsquedas
        }

        long startTime = System.currentTimeMillis();
        boolean success = false;

        try {
            if ("ordenamiento".equalsIgnoreCase(type)) {

                if ("Burbuja".equalsIgnoreCase(name)) {
                    BubbleSort.sort(workingArray);
                    success = true;

                } else if ("Inserción".equalsIgnoreCase(name) || "Insercion".equalsIgnoreCase(name)) {
                    InsertionSort.sort(workingArray);
                    success = true;

                } else if ("QuickSort".equalsIgnoreCase(name)) {
                    QuickSort.sort(workingArray);
                    success = true;
                }

            } else if ("busqueda".equalsIgnoreCase(type)) {

                int index = -1;

                if ("Búsqueda Secuencial".equalsIgnoreCase(name) ||
                        "Busqueda Secuencial".equalsIgnoreCase(name)) {

                    index = SequentialSearch.search(workingArray, searchValue);

                } else if ("Búsqueda Binaria".equalsIgnoreCase(name) ||
                        "Busqueda Binaria".equalsIgnoreCase(name)) {

                    index = BinarySearch.search(workingArray, searchValue);
                }

                success = (index != -1);
            }

        } catch (Exception e) {
            e.printStackTrace();
            success = false;
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        result = new AlgorithmResult(name, type, duration, success);
    }


//    @Override
//    public void run() {
//        int[] workingArray = baseArray.clone();
//
//        long startTime = System.currentTimeMillis();
//        boolean success = false;
//
//        try {
//            if ("ordenamiento".equalsIgnoreCase(type)) {
//
//                if ("Burbuja".equalsIgnoreCase(name)) {
//                    BubbleSort.sort(workingArray);
//                    success = true;
//
//                } else if ("Inserción".equalsIgnoreCase(name) || "Insercion".equalsIgnoreCase(name)) {
//                    InsertionSort.sort(workingArray);
//                    success = true;
//
//                } else if ("QuickSort".equalsIgnoreCase(name)) {
//                    QuickSort.sort(workingArray);
//                    success = true;
//                }
//
//            } else if ("busqueda".equalsIgnoreCase(type)) {
//
//                int index = -1;
//
//                if ("Búsqueda Secuencial".equalsIgnoreCase(name) ||
//                        "Busqueda Secuencial".equalsIgnoreCase(name)) {
//
//                    index = SequentialSearch.search(workingArray, searchValue);
//
//                } else if ("Búsqueda Binaria".equalsIgnoreCase(name) ||
//                        "Busqueda Binaria".equalsIgnoreCase(name)) {
//
//                    // OJO: workingArray ya viene ordenado desde MainWindow
//                    index = BinarySearch.search(workingArray, searchValue);
//                }
//
//                success = (index != -1);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            success = false;
//        }
//
//        long endTime = System.currentTimeMillis();
//        long duration = endTime - startTime;
//
//        result = new AlgorithmResult(name, type, duration, success);
//        System.out.println("Hilo " + name + " terminó en " + duration + " ms");
//    }
}
