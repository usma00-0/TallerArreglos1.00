package EjerciciosArrays;

public class Ejercicio3 {
    //Almacenar en un arreglo de 10 posiciones los 10 números primos comprendidos entre 100 y 300.
    //Luego mostrarlos en pantalla.
    public static void main(String[] args){
        int[] numeros = {101, 103, 107, 109, 113, 127, 131, 137, 139, 149};
        System.out.println("Los numeros comprendidos entre 100 y 300 son: ");
        for(int i=0; i<numeros.length; i++){
            System.out.println(numeros[i]);
        }
    }
}
