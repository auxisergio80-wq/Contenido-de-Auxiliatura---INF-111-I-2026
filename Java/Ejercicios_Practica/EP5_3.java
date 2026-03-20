package Ejercicios_Practica;

import java.util.Scanner;

public class EP5_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        System.out.print("x: ");
        double x = sc.nextDouble();

        double s = 0;
        int expo = 2;
        int aux = 1;
        int den = 1;
        int cont = 0;
        String signo = "+";

        for (int c = 1; c <= n; c++) {
            if (c == n) {
                signo = "";
            }
            System.out.print(x + " ** " + expo + " / " + den + " " + signo + " ");
            s = s + (Math.pow(x, expo) / den);
            den += 2;
            cont++;
            if (cont == expo) {
                expo = expo + aux;
                aux = aux * (-1);
                cont = 0;
            }
        }

        System.out.println();
        System.out.println("s: " + s);

        sc.close();
    }
}