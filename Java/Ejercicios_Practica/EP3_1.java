package Ejercicios_Practica;

import java.util.Scanner;

public class EP3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("n: ");
            n = sc.nextInt();
        } while (n <= 0);

        int s = 0;

        for (int c = 1; c <= n; c++) {
            s = s + c;
        }

        System.out.println("s: " + s);

        sc.close();
    }
}