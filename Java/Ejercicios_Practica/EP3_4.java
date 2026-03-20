package Ejercicios_Practica;

import java.util.Scanner;

public class EP3_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("n: ");
            n = sc.nextInt();
        } while (n < 0);

        int cont = 0;

        for (int c = 1; c <= n; c++) {
            if (n % c == 0) {
                cont++;
            }
        }

        if (cont == 0) {
            System.out.println(n + " es un numero Primo");
        } else {
            System.out.println(n + " No es un numero Primo");
        }

        sc.close();
    }
}