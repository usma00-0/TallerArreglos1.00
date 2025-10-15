package EjerciciosArrays;
import java.util.Scanner;
public class Ejercicio6 {
    //Leer 10 números enteros, almacenarlos en un arreglo y determinar si el promedio entero de estos
    //datos está almacenado en el arreglo.
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        int suma = 0;
        int promedio = 0;
        boolean encontrado = false;
        System.out.println("Ingrese 10 números: ");
        for (int i=0; i<10; i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            suma += numeros[i];
        }
        promedio = suma / 10;
        System.out.println("\nPromedio: " + promedio);
        for (int i=0; i<numeros.length; i++){
            if (numeros[i] == promedio){
                encontrado = true;
                break;
            }
        }
        if (encontrado){
            System.out.println("El promedio está almacenado en el arreglo");
        }else{
            System.out.println("El promedio no está almacenado en el arreglo");
        }
    }
}
