import java.util.Scanner;

public class Ejer2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("----------|| NUMEROS PARES ||----------");
        int pares = 0;
        System.out.println("Cuantos numeros va a ingresar?: ");
        int cant =  sc.nextInt();
        for (int i = 0; i < cant; i++){
            System.out.println("Ingrese el numero "+(i+1)+": ");
            int num  = sc.nextInt();
            if(num%2 == 0){
                pares += 1;
            }
        }
        System.out.println("Pares: "+pares);
    }
}
