/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.matrixprocessor;

/**
 *
 * @author javie
 */
public class MatrixProcessor {

    public static void main(String[] args) {

        // Matriz A
        double[][] matrizA = {
            {-3, 1, -5},
            {-2, 1, -4},
            {-5, 9, 0}
        };

        // Matriz B
        double[][] matrizB = {
            {-6, -8, -7},
            {-9, -9, -6},
            {2, 5, 2}
        };

        // SUMA
        double[][] suma = sumar(matrizA, matrizB);

        // RESTA
        double[][] resta = restar(matrizA, matrizB);

        // MULTIPLICACIÓN
        double[][] multiplicacion = multiplicar(matrizA, matrizB);

        // Mostrar resultados
        System.out.println("--- SUMA ---");
        imprimir(suma);

        System.out.println("\n--- RESTA ---");
        imprimir(resta);

        System.out.println("\n--- MULTIPLICACIÓN ---");
        imprimir(multiplicacion);
    }

    // Método suma
    public static double[][] sumar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                resultado[i][j] = a[i][j] + b[i][j];
            }
        }

        return resultado;
    }

    // Método resta
    public static double[][] restar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                resultado[i][j] = a[i][j] - b[i][j];
            }
        }

        return resultado;
    }

    // Método multiplicación
    public static double[][] multiplicar(double[][] a, double[][] b) {

        int filasA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;

        double[][] resultado = new double[filasA][colsB];

        for (int i = 0; i < filasA; i++) {

            for (int j = 0; j < colsB; j++) {

                double acumulador = 0;

                for (int k = 0; k < colsA; k++) {

                    acumulador += a[i][k] * b[k][j];
                }

                resultado[i][j] = acumulador;
            }
        }

        return resultado;
    }

    // Método imprimir
    public static void imprimir(double[][] matriz) {

        for (double[] fila : matriz) {

            System.out.print("[ ");

            for (double valor : fila) {

                System.out.print(valor + " ");
            }

            System.out.println("]");
        }
    }
}