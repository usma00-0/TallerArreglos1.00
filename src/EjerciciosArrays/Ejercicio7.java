package EjerciciosArrays;
import java.util.Scanner;

public class Ejercicio7 {
    //Leer 10 números enteros, almacenarlos en un arreglo y determinar en qué posición está el número
    //cuya suma de dígitos sea la mayor.
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        int suma;
        int sumaMaxima = 0;
        int posicion = 0;
        System.out.println("Ingrese 10 números: ");
        for (int i=0; i<10; i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            suma = 0;
            int numero = numeros[i];
            while (numero != 0){
                suma += numero % 10;
                numero /= 10;
            }
            if (suma > sumaMaxima){
                sumaMaxima = suma;
                posicion = i;
            }
        }
        System.out.println("\nEl número con la suma de dígitos mayor es: " + numeros[posicion]);
        System.out.println("Posición: " + (posicion + 1));
    }
}
