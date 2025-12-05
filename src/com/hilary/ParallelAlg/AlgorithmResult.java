package com.hilary.ParallelAlg;

public class AlgorithmResult {

    private final String name;
    private final String type;
    private final long timeMillis;
    private final boolean success;

    public AlgorithmResult(String name, String type, long timeMillis, boolean success) {
        this.name = name;
        this.type = type;
        this.timeMillis = timeMillis;
        this.success = success;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public long getTimeMillis() {
        return timeMillis;
    }

    public boolean isSuccess() {
        return success;
    }

    @Override
    public String toString() {
        return "Algoritmo: " + name +
                " | Tipo: " + type +
                " | Tiempo: " + timeMillis + " ms" +
                " | Éxito: " + success + "\n";
    }
}
