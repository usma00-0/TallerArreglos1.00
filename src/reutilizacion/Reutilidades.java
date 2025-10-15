package reutilizacion;

import javax.swing.*;

public class Reutilidades {
    public static int readInteger(String message){
        //int numero=0;
        try{
            return Integer.parseInt(JOptionPane.showInputDialog(message));
        } catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,
                    "No sea bruto le pedí un número");

        }
        return 0;


        //return numero;
    }

    public static int[] readIntegerArray(String message, int size){
        int[] array = new int[size];
            for(int i = 0; i < size; i++){
                array[i] = readInteger(message + (i+1));
        }
        return array;
    }

    public static long calculateFactorial(int n){
        long factorial = 1;
        for (int i = 1; i <= n; i++){
            factorial *= i;
        }
        return factorial;
    }

    public static String showArrayInteger(int[] array){
        String  result = "";
        for(int i = 0; i < array.length; i++){
            result += array[i] + " \n";
        }
        return result;
    }

    public static String showArrayLongs(long[] array){
        String  result = "";
        for(int i = 0; i < array.length; i++){
            result += array[i] + " \n";
        }
        return result;
    }

    //Ejercicio 1.
    public static long calculateMayor(int n) {
        long mayor = 0;
        int[] numeros = new int[n];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        return mayor;
    }

    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean terminaEnCuatro (int numero) {
        return Math.abs(numero) % 10 == 4;
    }
}
