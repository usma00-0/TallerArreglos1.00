
package EjerciciosArrays;

import model.Estudiante;
import java.util.Scanner;

public class Ejercicio10 {
    public static void execute() {
        Scanner scanner = new Scanner(System.in);
        Estudiante[] estudiantes = new Estudiante[50];
        
        System.out.print("Ingrese el número de estudiantes a encuestar (máx 50): ");
        int n=scanner.nextInt();
        
        //Validar que n esté en el rango correcto
        if(n <= 0 || n > 50) {
            System.out.println("Número de estudiantes no válido. Debe ser entre 1 y 50.");
            return;
        }
        
        //Leer datos de los estudiantes
        for(int i = 0; i < n; i++) {
            System.out.println("\nEstudiante #" + (i + 1));
            
            System.out.print("Cédula: ");
            String cedula = scanner.next();
            
            //Validar género
            byte genero = 0;
            boolean generoValido = false;
            while(!generoValido) {
                System.out.print("Género (1 - Masculino, 2 - Femenino): ");
                genero = scanner.nextByte();
                if (genero == 1 || genero == 2) {
                    generoValido = true;
                } else {
                    System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
            
            // Validar si trabaja
            byte trabaja=0;
            boolean trabajoValido=false;
            while (!trabajoValido) {
                System.out.print("Trabaja? (1  Si, 2  No): ");
                trabaja=scanner.nextByte();
                if (trabaja==1 || trabaja==2) {
                    trabajoValido = true;
                } else {
                    System.out.println("Opcion no valida. Intente de nuevo.");
                }
            }
            
            double sueldo=0;
            if(trabaja==1) {
                System.out.print("Sueldo: ");
                sueldo=scanner.nextDouble();
            }
            
            estudiantes[i]=new Estudiante(cedula, genero, sueldo, trabaja==1);
        }
        
        //Contadores para estadísticas
        int totalHombres=0;
        int totalMujeres=0;
        int hombresTrabajan=0;
        int mujeresTrabajan=0;
        double sumaSueldosHombres=0;
        double sumaSueldosMujeres=0;
        
        //Procesar datos
        for(int i=0; i<n; i++) {
            Estudiante e=estudiantes[i];
            if(e.getGender()==1) { //Hombre
                totalHombres++;
                if(e.isWork()) {
                    hombresTrabajan++;
                    sumaSueldosHombres += e.getSalary();
                }
            }else{ // Mujer
                totalMujeres++;
                if(e.isWork()) {
                    mujeresTrabajan++;
                    sumaSueldosMujeres += e.getSalary();
                }
            }
        }
        
        //Calcular porcentajes
        double porcHombres=(totalHombres * 100.0) / n;
        double porcMujeres=(totalMujeres * 100.0) / n;
        
        //Mostrar resultados
        System.out.println("\nRESULTADOS DE LA ENCUESTA");
        System.out.printf("Porcentaje de hombres: %.2f%%\n", porcHombres); //%.2f%% Porcentaje con dos decimales printf es para imprimir texto en java y poder a utilizar %.2f%%
        System.out.printf("Porcentaje de mujeres: %.2f%%\n", porcMujeres);
        
        //Estadísticas de hombres que trabajan
        if(totalHombres > 0) {
            double porcHombresTrabajan=(hombresTrabajan*100.0) / totalHombres;
            double sueldoPromedioHombres=hombresTrabajan>0 ? sumaSueldosHombres /hombresTrabajan : 0;
            System.out.printf("\nHombres que trabajan: \n", porcHombresTrabajan);
            System.out.printf("Sueldo promedio de hombres que trabajan: $%,.2f\n", sueldoPromedioHombres);
        }
        
        //Estadísticas de mujeres que trabajan
        if(totalMujeres>0) {
            double porcMujeresTrabajan=(mujeresTrabajan*100.0)/totalMujeres;
            double sueldoPromedioMujeres=mujeresTrabajan>0 ? sumaSueldosMujeres/mujeresTrabajan : 0;
            System.out.printf("\nMujeres que trabajan: %.2f%%\n", porcMujeresTrabajan);
            System.out.printf("Sueldo promedio de mujeres que trabajan: $%,.2f\n", sueldoPromedioMujeres);
        }
        
        scanner.close();
    }
}
