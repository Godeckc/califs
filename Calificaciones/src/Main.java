//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main (String [] args ){
        Scanner sc = new Scanner (System.in);

        System.out.println("Ingresa el nombre completo");
        String nombre = sc.nextLine();

        System.out.println("Ingresa tu carrera");
        String carrera = sc.nextLine();

        System.out.println("Ingresa primera calificacion");
        int calif1 = sc.nextInt();
        System.out.println("Ingresa segunda calificacion");
        int calif2 = sc.nextInt();
        System.out.println("Ingresa tercera calificacion");
        int calif3 = sc.nextInt();

        System.out.println("Tu nombre es" + nombre);
        System.out.println("Tu carrera es" + carrera);

        int promedio = (calif1 + calif2 +calif3)/3;
        if (promedio ==10){
            System.out.println("Calificacion de excelencia");
        } else if (promedio >= 7){
            System.out.println("Si aprobo");
        } else {
            System.out.println("no aprobo");
        }

    }
}