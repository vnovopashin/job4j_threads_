package ru.job4j.pools;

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

    public static Sums[] asyncSum(int[][] matrix) {
        return null;
    }
}
