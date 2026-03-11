import java.util.Scanner;
public class CEjercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos números primos deseas ver?: ");
        int n = sc.nextInt();
        int contPrimosEncontrados = 0;
        int numeroEvaluar = 2;
        System.out.println("Los primeros " + n + " números primos son:");
        while (contPrimosEncontrados < n) {
            int divisores = 0;
            for (int i = 1; i <= numeroEvaluar; i++) {
                if (numeroEvaluar % i == 0) {
                    divisores++;
                }
            }
            if (divisores == 2) {
                System.out.print(numeroEvaluar + " ");
                contPrimosEncontrados++;
            }
            numeroEvaluar++;
        }
        System.out.println();
        sc.close();
    }
}