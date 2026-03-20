package Ejercicios_Practica;

import java.util.Scanner;

public class EP3_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("n: ");
            n = sc.nextInt();
        } while (n < 0 || n > 1000);

        int cont = 0;
        int b = 0;

        while (b * b <= n) {
            int a = n - (b * b);
            if (a >= 0 && a <= n) {
                cont++;
            }
            b++;
        }

        System.out.println("cont: " + cont);

        sc.close();
    }
}