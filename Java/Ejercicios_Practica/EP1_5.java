package Ejercicios_Practica;

import java.util.Scanner;

public class EP1_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("R1: ");
        double R1 = sc.nextDouble();

        System.out.print("R2: ");
        double R2 = sc.nextDouble();

        double Rp = (R1 * R2) / (R1 + R2);

        System.out.println("Rp: " + Rp);

        sc.close();
    }
}