package EjerciciosArrays;
import reutilizacion.Reutilidades;
import java.util.Scanner;
import static reutilizacion.Reutilidades.terminaEnCuatro;
public class Ejercicio4 {
    //Leer 10 números enteros, almacenarlos en un arreglo y determinar en qué posiciones se encuentran
    //los números terminados en 4.
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        boolean encontrado = false;

        System.out.println("Ingrese 10 números: ");
        for (int i=0; i<10; i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        System.out.println("\nNúmeros que terminan en 4:");
        for (int i = 0; i < numeros.length; i++) {
            if (Reutilidades.terminaEnCuatro(numeros[i])) {
                System.out.println("Posición " + i + ": " + numeros[i]);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron números que terminen en 4");
        }

        scanner.close();
    }
}
