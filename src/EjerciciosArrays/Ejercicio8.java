package EjerciciosArrays;

import reutilizacion.Reutilidades;
import javax.swing.*;
import java.util.Scanner;
public class Ejercicio8 {
    //Leer 10 números enteros, almacenarlos en un arreglo y calcularle el factorial a cada uno de los
    //números leídos almacenándolos en otro arreglo, luego mostrar en pantalla cada número con su
    //factorial.
    public static void execute() {
        int size = Reutilidades.readInteger("Ingrese la cantidad de números");
        int[] numeros = Reutilidades.readIntegerArray("Ingrese número ",size);
        //  la parte del factorial
        long[] factorials = new long[size];
        for(int i=0; i<size; i++) {
            factorials[i] = Reutilidades.calculateFactorial(numeros[i]);
        }
        JOptionPane.showMessageDialog(null, Reutilidades.showArrayLongs(factorials));
    }

}
