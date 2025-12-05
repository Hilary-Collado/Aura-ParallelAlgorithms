package com.hilary.ParallelAlg;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class MainWindow extends JFrame {
    private JTextArea resultArea;
    private JButton startButton;
    private JSpinner sizeSpinner;

    public MainWindow() {
        setTitle("Simulador de Carrera de Algoritmos Paralelos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ========================
        // PANEL SUPERIOR: CONTROLES
        // ========================
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel sizeLabel = new JLabel("Array Size:");
        sizeSpinner = new JSpinner(new SpinnerNumberModel(100000, 1000, 1000000, 1000));

        startButton = new JButton("Begin");

        topPanel.add(sizeLabel);
        topPanel.add(sizeSpinner);
        topPanel.add(startButton);

        // ========================
        // PANEL CENTRAL: RESULTADOS
        // ========================
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(resultArea);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        setContentPane(mainPanel);

        startButton.addActionListener(e -> runRaceInBackground());
    }

    private void runRaceInBackground() {
        startButton.setEnabled(false);
        resultArea.setText("Preparing a race..\n");

        int size = (int) sizeSpinner.getValue();
        int maxValue = 1000;

        long memoriaAntes = Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory();

        SwingWorker<List<AlgorithmResult>, String> worker = new SwingWorker<>() {

            @Override
            protected List<AlgorithmResult> doInBackground() throws Exception {
                publish("Generating a base array of " + size + " elements...\n");

                int[] baseArray = ArrayGenerator.generateRandomArray(size, maxValue);
//                int searchValue = baseArray[baseArray.length / 2];

                Random random = new Random();
                boolean searchExists = random.nextBoolean();

                int searchValue;
                if (searchExists) {
                    searchValue = SearchValueGenerator.pickValueInside(baseArray);
                    publish("Test case: value EXIST in the array.\n");
                } else {
                    searchValue = SearchValueGenerator.pickValueOutside(baseArray);
                    publish("Test Case:  value doesn't EXIST in the array.\n");
                }

                publish("Value to look for (target): " + searchValue + "\n");


                int[] sortedArray = baseArray.clone();
                Arrays.sort(sortedArray);

                publish("Creating algorithms...\n");

                List<AlgorithmRunner> runners = new ArrayList<>();
                //ordering algorithm
                runners.add(new AlgorithmRunner("Burbuja", "ordenamiento", baseArray, searchValue));
                runners.add(new AlgorithmRunner("Inserción", "ordenamiento", baseArray, searchValue));
                runners.add(new AlgorithmRunner("QuickSort", "ordenamiento", baseArray, searchValue));

                //search algorithm
                runners.add(new AlgorithmRunner("Búsqueda Secuencial", "busqueda", sortedArray, searchValue));
                runners.add(new AlgorithmRunner("Búsqueda Binaria", "busqueda", sortedArray, searchValue));

                //Los hilos
                List<Thread> threads = new ArrayList<>();
                for (AlgorithmRunner runner : runners) {
                    Thread t = new Thread(runner);
                    threads.add(t);
                }

                publish("Calculating...\n");

                long startGlobal = System.currentTimeMillis();

                for (Thread t : threads) {
                    t.start();
                }

                for (Thread t : threads) {
                    t.join();
                }

                long endGlobal = System.currentTimeMillis();
                long totalTime = endGlobal - startGlobal;

                publish("All algorithms have finished. Total approximate time: " +
                        totalTime + " ms\n\n");


                List<AlgorithmResult> results = new ArrayList<>();
                for (AlgorithmRunner runner : runners) {
                    results.add(runner.getResult());
                }

                return results;
            }


            @Override
            protected void process(java.util.List<String> chunks) {
                for (String msg : chunks) {
                    resultArea.append(msg);
                }
            }


            @Override
            protected void done() {
                try {
                    List<AlgorithmResult> results = get();

                    resultArea.append("=== Results ===\n");
                    for (AlgorithmResult r : results) {
                        resultArea.append(r.toString() + "\n");
                    }

                    List<AlgorithmResult> ordenamientos = new ArrayList<>();
                    List<AlgorithmResult> busquedas = new ArrayList<>();

                    for (AlgorithmResult r : results) {
                        if (r.getType().equalsIgnoreCase("ordenamiento")) {
                            ordenamientos.add(r);
                        } else if (r.getType().equalsIgnoreCase("busqueda")) {
                            busquedas.add(r);
                        }
                    }

                    AlgorithmResult winnerOrdering = null;

                    for (AlgorithmResult r : ordenamientos) {
                        if (r.isSuccess()) {
                            if (winnerOrdering == null ||
                                    r.getTimeMillis() < winnerOrdering.getTimeMillis()) {

                                winnerOrdering = r;
                            }
                        }
                    }

                    resultArea.append("\n=== WINNER RANKING ===\n");

                    if (winnerOrdering != null) {
                        resultArea.append("🏆 " + winnerOrdering.getName() +
                                " con " + winnerOrdering.getTimeMillis() + " ms\n");
                    } else {
                        resultArea.append("No sorting algorithm was successful\n");
                    }

                    AlgorithmResult winnerSearch = null;

                    for (AlgorithmResult r : busquedas) {
                        if (r.isSuccess()) {
                            if (winnerSearch == null ||
                                    r.getTimeMillis() < winnerSearch.getTimeMillis()) {

                                winnerSearch = r;
                            }
                        }
                    }

                    resultArea.append("\n=== WINNER SEARCH ===\n");

                    if (winnerSearch != null) {
                        resultArea.append("🏆 " + winnerSearch.getName() +
                                " con " + winnerSearch.getTimeMillis() + " ms\n");
                    } else {
                        resultArea.append("No search algorithm found the value\n");
                    }



                    long memoriaDespues = Runtime.getRuntime().totalMemory()
                            - Runtime.getRuntime().freeMemory();
                    long memoriaUsada = memoriaDespues - memoriaAntes;

                    resultArea.append("\n=== USED MEMORY ===\n");
                    resultArea.append(memoriaUsada / 1024 + " KB (" +
                            memoriaUsada / (1024*1024) + " MB)\n");

                } catch (Exception ex) {
                    resultArea.append("Error al ejecutar la carrera: " + ex.getMessage() + "\n");
                    ex.printStackTrace();
                } finally {
                    startButton.setEnabled(true);
                }
            }
        };


        worker.execute();
    }
}
