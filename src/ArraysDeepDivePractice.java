import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");
        int[][] matrix = new int[3][4];
        int value = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                matrix[i][j] = value++;
            }
        }
        displayMatrix(matrix);

        String[][] board = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        board[0][0] = "X"; board[1][1] = "X"; board[2][2] = "X";
        board[0][2] = "O"; board[1][0] = "O"; board[2][1] = "O";
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];
        value = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = value++;
            }
        }
        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Row " + i + ": " + Arrays.toString(jagged[i]));
        }

        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};
        int[][] sum = addMatrices(m1, m2);
        int[][] scalar = multiplyByScalar(m1, 2);
        displayMatrix(sum);
        displayMatrix(scalar);

        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        int[] sorted = sortArray(numbers);
        int[] reversed = reverseArray(sorted);
        int[] minMax = findMinMax(numbers);
        System.out.println("Sorted: " + Arrays.toString(sorted));
        System.out.println("Reversed: " + Arrays.toString(reversed));
        System.out.println("Min/Max: " + Arrays.toString(minMax));

        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Original: " + Arrays.toString(data));
        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));
        System.out.println("Search 8: " + Arrays.binarySearch(data, 8));
        Arrays.fill(data, 7);
        System.out.println("Filled: " + Arrays.toString(data));
        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy: " + Arrays.toString(copy));
        System.out.println("Equals: " + Arrays.equals(data, copy));

        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] arr3D = new int[2][3][4];
        value = 1;
        for (int i = 0; i < arr3D.length; i++) {
            for (int j = 0; j < arr3D[i].length; j++) {
                for (int k = 0; k < arr3D[i][j].length; k++) {
                    arr3D[i][j][k] = value++;
                }
            }
        }
        for (int i = 0; i < arr3D.length; i++) {
            System.out.println("Matrix " + i + ":");
            displayMatrix(arr3D[i]);
        }

        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] grades = new int[5][4];
        fillRandomGrades(grades, 60, 100);
        System.out.print("Nama\t");
        for (String mk : mataKuliah) {
            System.out.print(mk + "\t");
        }
        System.out.println("Rata-rata");
        double[] rataMK = new double[mataKuliah.length];
        double maxAvg = -1;
        String bestStudent = "";
        for (int i = 0; i < grades.length; i++) {
            System.out.print(namaMahasiswa[i] + "\t");
            double avg = calculateAverage(grades[i]);
            if (avg > maxAvg) {
                maxAvg = avg;
                bestStudent = namaMahasiswa[i];
            }
            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j] + "\t");
                rataMK[j] += grades[i][j];
            }
            System.out.println(avg);
        }
        System.out.print("Rata2MK\t");
        for (int j = 0; j < mataKuliah.length; j++) {
            System.out.print(rataMK[j] / grades.length + "\t");
        }
        System.out.println();
        System.out.println("Mahasiswa terbaik: " + bestStudent);
    }

    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int[][] result = new int[matrix1.length][matrix1[0].length];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int[][] result = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    public static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    public static int[] reverseArray(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - 1 - i];
        }
        return result;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        return new int[]{min, max};
    }

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    public static double calculateAverage(int[] values) {
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.length;
    }
}
