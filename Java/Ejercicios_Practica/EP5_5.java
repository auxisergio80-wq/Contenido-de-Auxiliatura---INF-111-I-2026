package Ejercicios_Practica;

import java.util.Scanner;

public class EP5_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        System.out.print("x: ");
        double x = sc.nextDouble();

        double s = 0;
        int expo = 2;
        int den = 1;
        int den2 = 2;
        int aux = 2;
        int aux2 = 3;
        int cont = 0;
        int cont2 = 0;
        int cont3 = 0;
        int sw = 1;
        String signo = "+";

        for (int c = 1; c <= n; c++) {
            if (c == n) {
                signo = "";
            }
            if (sw == 1) {
                System.out.print(x + " ** " + expo + " / " + den + " " + signo + " ");
                s = s + (Math.pow(x, expo) / den);
                cont++;
            } else {
                System.out.print(x + " ** " + expo + " / " + den2 + " " + signo + " ");
                s = s + (Math.pow(x, expo) / den2);
                den2++;
                sw = 1;
                int sw2 = 1;
                while (sw2 == 1) {
                    for (int i = 1; i <= den2; i++) {
                        if (den2 % i == 0) {
                            cont2++;
                        }
                    }
                    if (cont2 == 2) {
                        sw2 = 0;
                        cont2 = 0;
                    } else {
                        den2++;
                        cont2 = 0;
                    }
                }
            }
            cont3++;
            if (cont == den) {
                sw = 0;
                cont = 0;
                den = den + 1;
            }
            if (cont3 == aux2) {
                cont3 = 0;
                expo += aux;
                aux2 += aux;
                aux = aux * (-1);
            }
        }

        System.out.println();
        System.out.println("s: " + s);

        sc.close();
    }
}