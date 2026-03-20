package Ejercicios_Practica;

import java.util.Scanner;

public class EP2_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("la1: ");
        int la1 = sc.nextInt();

        System.out.print("la2: ");
        int la2 = sc.nextInt();

        System.out.print("la3: ");
        int la3 = sc.nextInt();

        if (la1 > la2 && la1 > la3) {
            if (la2 + la3 > la1) {
                if (la2 == la3) {
                    System.out.println("Triangulo isoceles");
                } else {
                    System.out.println("Triangulo escaleno");
                }
            } else {
                System.out.println("No forma un triangulo");
            }
        } else {
            if (la2 > la1 && la2 > la3) {
                if (la1 + la3 > la2) {
                    if (la1 == la3) {
                        System.out.println("Triangulo isoceles");
                    } else {
                        System.out.println("Triangulo escaleno");
                    }
                } else {
                    System.out.println("No forma un triangulo");
                }
            } else {
                if (la3 > la1 && la3 > la2) {
                    if (la1 + la2 > la3) {
                        if (la1 == la2) {
                            System.out.println("Triangulo isoceles");
                        } else {
                            System.out.println("Triangulo escaleno");
                        }
                    } else {
                        System.out.println("No forma un triangulo");
                    }
                } else {
                    System.out.println("Triangulo equilatero");
                }
            }
        }

        sc.close();
    }
}