/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parte01;

/**
 *
 * @author ASUS
 */
public class PROBLEMA04 {

    public static void main(String[] args) {
        int n = 1;
        int limite = 8;
        int numerador = 1;
        int denominador = 1;
        String signo = "+";
        double suma = 0;
        double termino;
        String reporte = "";

        while (n <= limite) {
            if (n == 1) {
                signo = "";
            } else {
                if (n % 2 == 0) {
                    signo = " - ";
                } else {
                    signo = " + ";
                }
            }

            termino = (double) numerador / denominador;

            if (n % 2 == 0) {
                suma = suma - termino;
            } else {
                suma = suma + termino;
            }

            if (n == 1) {
                reporte = String.format("%s%d", reporte, numerador);
            } else {
                reporte = String.format("%s%s%d/%d", reporte, signo, numerador, denominador);
            }

            denominador = denominador + 2;
            n = n + 1;
        }

        reporte = String.format("%s\nResultado: %.4f\n", reporte, suma);
        System.out.printf("%s", reporte);
    }
}
