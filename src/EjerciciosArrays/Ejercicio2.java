package EjerciciosArrays;
import java.util.Scanner;

import static reutilizacion.Reutilidades.esPrimo;

public class Ejercicio2 {
    //Leer 10 enteros, almacenarlos en un arreglo y determinar en qué posición del arreglo está el mayor
    //número primo leído.
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("Ingrese 10 números: ");
        for (int i=0; i<10; i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        int primo = -1;
        int posicion = -1;

        //Encontrar el numero primo
        for(int i=0; i<numeros.length; i++ ){
            if(esPrimo(numeros[i])) {
                if(primo == -1 || numeros[i]>primo){
                    primo = numeros[i];
                    posicion = i;
                }
            }
        }

        if(posicion != -1) {
            System.out.println("El número primo mayor es: " + primo +  "en la posicion: "+posicion);
        }else{
        System.out.println("No se encontraron numeros primos");
        }
    }
}
