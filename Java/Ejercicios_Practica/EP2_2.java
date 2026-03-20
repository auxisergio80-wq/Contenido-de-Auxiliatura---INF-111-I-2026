package Ejercicios_Practica;

import java.util.Scanner;

public class EP2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("A: ");
        int A = sc.nextInt();

        System.out.print("B: ");
        int B = sc.nextInt();

        System.out.print("C: ");
        int C = sc.nextInt();

        if (A > B && A > C) {
            if (B > C) {
                System.out.println(C + " " + B + " " + A);
            } else {
                System.out.println(B + " " + C + " " + A);
            }
        } else {
            if (B > A && B > C) {
                if (A > C) {
                    System.out.println(C + " " + A + " " + B);
                } else {
                    System.out.println(A + " " + C + " " + B);
                }
            } else {
                if (A > B) {
                    System.out.println(B + " " + A + " " + C);
                } else {
                    System.out.println(A + " " + B + " " + C);
                }
            }
        }

        sc.close();
    }
}