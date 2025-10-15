package EjerciciosArrays;
import java.util.Scanner;

public class Ejercicio1 {
    //Leer 10 enteros, almacenarlos en un arreglo y determinar en qué posición del arreglo está el mayor
    //número leído.

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("Ingrese 10 números: ");
        for (int i=0; i<10; i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        
        int maximo = numeros[0];
        int posicion = 0;
        
        // Encontrar el número mayor y su posición
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
                posicion = i;
            }
        }
        
        System.out.println("\nNúmeros almacenados:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
        
        System.out.println("\nEl número mayor es: " + maximo);
        System.out.println("Se encuentra en la posición: " + posicion);
        
        scanner.close();
    }
}
