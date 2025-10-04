import java.util.Scanner;

public class Ejer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-----|| REQUISITOS PARA EL EQUIPO ||-----");
        System.out.println("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        int edad = 0;
        double altura = 0;
        while(edad <= 0){
            System.out.println("Ingrese su edad: ");
            edad = sc.nextInt();
        }while(altura <= 0){
            System.out.println("Ingrese su altura: ");
            altura = sc.nextDouble();
        }
        if (edad >= 18 && altura >= 1.60) {
            System.out.println("Felicidades "+nombre+" Aceptado para el equipo");
        } else {
            System.out.println(nombre+" Usted no cumple con los requisitos :C");
        }
    }
}
