package EjerciciosArrays;
import java.util.Scanner;
public class Ejercicio9 {
    //eer 10 números enteros, almacenarlos en un arreglo y mostrar en pantalla todos los enteros
    //comprendidos entre 1 y cada uno de los números almacenados en el arreglo
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        System.out.println("\nNúmeros comprendidos entre 1 y cada número ingresado:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Números entre 1 y " + numeros[i] + ":");
            for (int j = 1; j <= numeros[i]; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        scanner.close();
    }

}
