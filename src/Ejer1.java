import java.util.Scanner;

public class Ejer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------|| NOTAS DEL ESTUDIANTE ||----------");
        System.out.println("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        double nota = 0, promedio = 0, suma = 0;
        System.out.println("INGRESO DE NOTAS");
        for(int i=0; i<3; i++){
            System.out.print("Nota N"+(i+1)+": ");
            nota = sc.nextDouble();
            suma += nota;
        }
        promedio = suma/3;
        if (promedio >= 7){
            System.out.println("ESTUDIANTE "+nombre+" APROBADO CON PROMEDIO DE: "+promedio);
        }else{
            System.out.println("ESTUDIANTE "+nombre+" REPROBADO CON PROMEDIO DE: "+promedio);
        }
    }
}
