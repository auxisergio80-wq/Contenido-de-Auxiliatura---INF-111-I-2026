package Clase_Virtual;
import java.util.Scanner;
public class CVirtual5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número para verificar: ");
        int num = sc.nextInt();
        int a = 0;
        int b = 1;
        if (num == 0) {
            System.out.println("Pertenece a la secuencia de Fibonacci");
        } else {
            while (b < num) {
                int c = a + b;
                a = b;
                b = c;
            }
            if (b == num) {
                System.out.println("Pertenece a la secuencia de Fibonacci");
            } else {
                System.out.println("No pertenece a la secuencia de Fibonacci");
            }
        }
        sc.close();
    }
}