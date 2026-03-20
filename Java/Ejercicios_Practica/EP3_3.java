package Ejercicios_Practica;

import java.util.Scanner;

public class EP3_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("n: ");
            n = sc.nextInt();
        } while (n < 0);

        int f = 1;

        for (int c = 1; c <= n; c++) {
            f = f * c;
        }

        System.out.println("f: " + f);

        sc.close();
    }
}