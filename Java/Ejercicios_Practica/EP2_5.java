package Ejercicios_Practica;

import java.util.Scanner;

public class EP2_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("edad: ");
        int edad = sc.nextInt();

        System.out.print("esc: ");
        int esc = sc.nextInt();

        if (edad >= 18 && esc == 1) {
            System.out.println("Puede votar");
        } else {
            System.out.println("No puede votar");
        }

        sc.close();
    }
}