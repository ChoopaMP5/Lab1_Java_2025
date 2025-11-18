import java.util.Random;

/**
 * Lab 1 — Oleksandr Pakuliak IO-33.
 * Variant 3318.
 */
public class App {

    public static void main(String[] args) {
        try {
            final int rows = 4;
            final int cols = 4;

            double[][] matrixA = generateRandomMatrix(rows, cols);
            double[][] matrixB = generateRandomMatrix(rows, cols);

            System.out.println("\nМатриця A:");
            printMatrix(matrixA);

            System.out.println("\nМатриця B:");
            printMatrix(matrixB);

            double[][] matrixC = xorMatrices(matrixA, matrixB);

            System.out.println("\nXOR матриць:");
            printMatrix(matrixC);

            System.out.println("\nСума максимумів і мінімумів:");
            System.out.println(sumMaxMinColumns(matrixC));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    /**
     * Generates a rows x cols matrix with random values from -9 to 9.
     */
    private static double[][] generateRandomMatrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Розмір матриці повинен бути більше 0");
        }

        double[][] matrix = new double[rows][cols];
        Random random = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(19) - 9;
            }
        }

        return matrix;
    }

    /**
     * Prints a matrix to the console.
     */
    private static void printMatrix(double[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("Матриця для виводу порожня");
        }

        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%5.2f ", value);
            }
            System.out.println();
        }
    }

    /**
     * Performs XOR operation on two matrices of equal size.
     */
    private static double[][] xorMatrices(double[][] a, double[][] b) {
        if (a == null || b == null
                || a.length == 0 || b.length == 0
                || a[0].length == 0 || b[0].length == 0) {
            throw new IllegalArgumentException("Одна з матриць порожня");
        }

        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException("Матриці різного розміру");
        }

        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = ((int) a[i][j]) ^ ((int) b[i][j]);
            }
        }

        return result;
    }

    /**
     * Calculates the sum of column maxima (odd columns) and minima (even columns).
     */
    private static double sumMaxMinColumns(double[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("Матриця порожня");
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        double sum = 0;

        for (int j = 0; j < cols; j++) {
            double value = matrix[0][j];

            if ((j % 2) == 0) { 
                for (int i = 0; i < rows; i++) {
                    if (matrix[i][j] > value) {
                        value = matrix[i][j];
                    }
                }
            } else { 
                for (int i = 0; i < rows; i++) {
                    if (matrix[i][j] < value) {
                        value = matrix[i][j];
                    }
                }
            }

            sum += value;
        }

        return sum;
    }
}
