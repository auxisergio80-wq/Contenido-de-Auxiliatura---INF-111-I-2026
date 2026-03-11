package Clase_Virtual;
import java.util.Scanner;
public class CVirtual1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double la, an, al, pre, ren, AT, gn, cf;
        System.out.print("Largo: "); la = sc.nextDouble(); 
        System.out.print("Ancho: "); an = sc.nextDouble(); 
        System.out.print("Alto: "); al = sc.nextDouble(); 
        System.out.print("Precio Galón: "); pre = sc.nextDouble(); 
        System.out.print("Rendimiento: "); ren = sc.nextDouble();
        AT = 2 * (an * al) + 2 * (la * al);
        gn = AT / ren;
        cf = gn * pre * 1.15;
        System.out.printf("\nArea total: %.2f m2", AT);
        System.out.printf("\nGalones necesarios: %.2f", gn);
        System.out.printf("\nCosto final con adicionales: $%.2f", cf);
        sc.close();
    }
}
