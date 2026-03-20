package Ejercicios_Practica;

import java.util.Scanner;

public class EP2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if (num >= -1000 && num <= 1000) {
            if (num == 0) {
                System.out.println("Cero");
            } else {
                if (num > 0) {
                    System.out.println("Positivo");
                } else {
                    System.out.println("Negativo");
                }
            }
        } else {
            System.out.println("Numero fuera de rango");
        }

        sc.close();
    }
}