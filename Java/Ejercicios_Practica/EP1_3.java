package Ejercicios_Practica;

import java.util.Scanner;

public class EP1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("r1: ");
        int r1 = sc.nextInt();
        System.out.print("w1: ");
        int w1 = sc.nextInt();
        System.out.print("x1: ");
        int x1 = sc.nextInt();

        System.out.print("r2: ");
        int r2 = sc.nextInt();
        System.out.print("w2: ");
        int w2 = sc.nextInt();
        System.out.print("x2: ");
        int x2 = sc.nextInt();

        System.out.print("r3: ");
        int r3 = sc.nextInt();
        System.out.print("w3: ");
        int w3 = sc.nextInt();
        System.out.print("x3: ");
        int x3 = sc.nextInt();

        int s1 = (r1 * 4) + (w1 * 2) + (x1 * 1);
        int s2 = (r2 * 4) + (w2 * 2) + (x2 * 1);
        int s3 = (r3 * 4) + (w3 * 2) + (x3 * 1);

        System.out.println(s1 + " " + s2 + " " + s3);

        sc.close();
    }
}