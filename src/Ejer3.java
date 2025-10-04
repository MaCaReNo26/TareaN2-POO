import java.util.Scanner;

public class Ejer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------|| TABLA DE MULTIPLICAR ||----------");
        int numero = 0;
        while(numero < 1 || numero > 10){
            System.out.println("Ingrese un numero (Del 1 al 10): ");
            numero = sc.nextInt();
        }
        System.out.println("Tabla de multiplicar del N"+numero);
        for (int i = 1; i <= 10; i++) {
            System.out.println("- "+i+" * "+numero+" = "+(i*numero));
        }
    }
}
