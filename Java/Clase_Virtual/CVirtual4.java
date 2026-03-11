package Clase_Virtual;
import java.util.Scanner;
public class CVirtual4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número de filas (N): ");
        int n = sc.nextInt();
        int numeroActual = 1;
        System.out.println("Resultado:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(numeroActual + " ");
                numeroActual++;
            }
            System.out.println();
        }
        sc.close();
    }
}