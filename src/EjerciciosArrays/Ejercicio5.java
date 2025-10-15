package EjerciciosArrays;
import java.util.Scanner;


public class Ejercicio5 {
    //Leer 10 números enteros, almacenarlos en un arreglo y determinar cuántas veces está repetido el
    //mayor.
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        int mayor = 0; //Integer.MIN_VALUE; para numeros positivos o negativos
        int contador = 0;

        System.out.println("Ingrese 10 números: ");
        for (int i=0; i<10; i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        for (int i=0; i<numeros.length; i++){
            if (numeros[i] > mayor){
                mayor = numeros[i];
                contador = 1;
            }else if (numeros[i] == mayor){
                contador++;
            }
        }
        System.out.println("El mayor número es: " + mayor);
        System.out.println("Se repite " + contador + " veces");
    }
}
