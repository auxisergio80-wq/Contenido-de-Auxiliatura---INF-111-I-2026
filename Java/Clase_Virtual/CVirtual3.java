package Clase_Virtual;
import java.util.Scanner;
public class CVirtual3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a1, a2, a3;
        do {
            System.out.println("Ingrese los tres ángulos del triángulo:");
            a1 = sc.nextInt();
            a2 = sc.nextInt();
            a3 = sc.nextInt();
            if ((a1 + a2 + a3) != 180) {
                System.out.println("Error: La suma debe ser 180°. Intente de nuevo.");
            }
        } while ((a1 + a2 + a3) != 180);
        System.out.print("Triángulo Válido: ");
        if (a1 == 90 || a2 == 90 || a3 == 90) {
            System.out.println("Rectángulo");
        } else if (a1 > 90 || a2 > 90 || a3 > 90) {
            System.out.println("Obtusángulo");
        } else {
            System.out.println("Acutángulo");
        }

        sc.close();
    }
}