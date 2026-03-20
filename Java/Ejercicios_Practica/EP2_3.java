package Ejercicios_Practica;

import java.util.Scanner;

public class EP2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("c: ");
        char c = sc.next().charAt(0);

        if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
            String tipo;
            if (c >= 'A' && c <= 'Z') {
                tipo = "MAYUSCULA";
            } else {
                tipo = "minuscula";
            }

            String letra;
            if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U' ||
                c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                letra = "vocal";
            } else {
                letra = "consonante";
            }

            System.out.println(tipo + " " + letra);

        } else {
            System.out.println("Entrada Invalida");
        }

        sc.close();
    }
}