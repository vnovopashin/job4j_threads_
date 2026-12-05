package ru.job4j.pools;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class RolColSum {

    public static class Sums {
        private int rowSum;
        private int colSum;

        public int getRowSum() {
            return rowSum;
        }

        public void setRowSum(int rowSum) {
            this.rowSum = rowSum;
        }

        public int getColSum() {
            return colSum;
        }

        public void setColSum(int colSum) {
            this.colSum = colSum;
        }
    }

    public static Sums[] sum(int[][] matrix) {
        Sums[] sums = new Sums[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            int totalRowSum = 0;
            int totalColSum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                totalRowSum += matrix[i][j];
                totalColSum += matrix[j][i];
            }
            Sums sum = new Sums();
            sum.setRowSum(totalRowSum);
            sum.setColSum(totalColSum);
            sums[i] = sum;
        }
        return sums;
    }

    public static Sums[] asyncSum(int[][] matrix) throws ExecutionException, InterruptedException {
        Sums[] sums = new Sums[matrix.length];
        List<CompletableFuture<Sums>> futures = new ArrayList<>(matrix.length);
        for (int i = 0; i < matrix.length; i++) {
            futures.add(getTask(matrix, i));
        }
        for (int i = 0; i < matrix.length; i++) {
            sums[i] = futures.get(i).get();
        }
        return sums;
    }

    private static CompletableFuture<Sums> getTask(int[][] matrix, int index) {
        return CompletableFuture.supplyAsync(() -> {
            int totalRowSum = 0;
            int totalColSum = 0;
            for (int i = 0; i < matrix.length; i++) {
                totalRowSum += matrix[index][i];
                totalColSum += matrix[i][index];
            }
            Sums sums = new Sums();
            sums.setRowSum(totalRowSum);
            sums.setColSum(totalColSum);
            return sums;
        });
    }
}