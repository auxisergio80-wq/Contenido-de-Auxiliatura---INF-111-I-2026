package Clase_Virtual;
import java.util.Scanner;
public class CVirtual2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double pro;
        int ed,ing;
        pro=sc.nextDouble(); 
        ed=sc.nextInt(); 
        ing=sc.nextInt();
        if(pro>=9.5 && ed <25){
            System.out.println("Beca Completa");
        }
        else{
            if(pro>8.5 || ing<500){
                System.out.println("Beca Parcial");
            }
            else{
                System.out.println("No hay beca");
            }
        }
        sc.close();
    }
}
