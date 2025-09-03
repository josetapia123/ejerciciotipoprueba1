package com.mycompany.ejerciciotipopruebajosetapia;

/**
 *
 * @author tapia
 */

import java.util.Scanner;
public class EjercicioTipoPruebaJoseTapia {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Creación de objetos por ahora vacíos
        Estudiante estudiante1 = new Estudiante();
        Docente docente1 = new Docente();
        Sede sede1 = new Sede();
        Asignatura asignatura1 = new Asignatura();
        
        // Print de el menú
        System.out.println("--- SISTEMA DE REGISTRO DE ASIGNATURAS ---\n");
        System.out.println("1: Ingresar Estudiante");
        System.out.println("2: Ingresar Docente");
        System.out.println("3: Ingresar Asignatura");
        System.out.println("4: Calcular resultados");
        System.out.println("5: Salir\n");
 
        int contador = 0;
        
        // Ciclo while que repite la opción del menú
        while (true) {
            System.out.print("Ingrese una opcion (1-5): \n");
            int opcion = input.nextInt();
            input.nextLine();

            // Se crean casos para ejecutar según que se eliga en "opcion"
            switch (opcion) {
                case 1:
                    System.out.print("--INGRESO DEL ESTUDIANTE--\n");
                    
                    System.out.print("Ingrese el RUT del estudiante: ");
                    estudiante1.setRutE(input.nextLine());
                    
                    System.out.print("Ingrese el nombre del estudiante: ");
                    estudiante1.setNombreE(input.nextLine());
                    
                    System.out.print("Ingrese la edad del estudiante: ");
                    estudiante1.setEdadE(input.nextInt());
                    input.nextLine();
                    
                    System.out.print("Ingrese la fecha de nacimiento del estudiante (dd/mm/aaaa): \n");
                    estudiante1.setFechaNacE(input.nextLine());
                    
                    if (estudiante1.getEdadE()<18){
                        System.out.println("La edad no puede ser menor a 18 anios");
                    }
                    if (estudiante1.getEdadE()>100){
                        System.out.println("La edad no puede ser mayor a 100 anios");
                    }
                    else if (estudiante1.getEdadE()>=18 && estudiante1.getEdadE()<100){
                        System.out.print("Estudiante ingresado con exito\n");
                    }
                    break;
                case 2:
                    System.out.print("--INGRESO DEL DOCENTE--\n");
                    
                    System.out.print("Ingrese el RUT del docente: ");
                    docente1.setRutD(input.nextLine());
                    
                    System.out.print("Ingrese el numero de docente: ");
                    docente1.setNroD(input.nextInt());
                    input.nextLine();
                    
                    System.out.print("Ingrese el nombre del docente: ");
                    docente1.setNombreD(input.nextLine());
                    
                    System.out.print("Ingrese la fecha de ingreso (dd/mm/aaaa): ");
                    docente1.setFechaIngresoD(input.nextLine());
                    
                    System.out.print("Ingrese la sede del docente: ");
                    docente1.setSedeD(input.nextLine());
                    
                    System.out.print("El docente se ha registrado exitosamente\n");
                    break;
                case 3:
                    System.out.print("--INGRESO DE ASIGNATURA--\n");
                    
                    System.out.print("Ingrese el codigo de la asignatura: ");
                    asignatura1.setCodigoAsignatura(input.nextLine());
                    
                    System.out.print("Ingrese el nombre de la asignatura: ");
                    asignatura1.setNombreAsignatura(input.nextLine());
                    
                    System.out.print("Ingrese el nombre del estudiante: ");
                    asignatura1.setNombreEstudiante(input.nextLine());
                    
                    System.out.print("Ingrese el nombre del docente que dicta la asignatura: ");
                    asignatura1.setDocenteDicta(input.nextLine());
                    
                    System.out.print("Ingrese la primera nota: ");
                    asignatura1.setNota1(input.nextFloat());
                    input.nextLine();
                    
                    System.out.print("Ingrese la segunda nota: ");
                    asignatura1.setNota2(input.nextFloat());
                    input.nextLine();
                    
                    System.out.print("Ingrese la tercera nota: ");
                    asignatura1.setNota3(input.nextFloat());
                    input.nextLine();
                    
                    if (asignatura1.getNombreEstudiante() == ""){
                        System.out.println("El nombre del estudiante no puede estar vacio.");
                    }
                    if (asignatura1.getDocenteDicta() == ""){
                        System.out.println("El nombre del docente no puede estar vacio.");
                    }
                    if (asignatura1.getDocenteDicta() != "" && asignatura1.getDocenteDicta() != ""){
                        System.out.print("Asignatura inscrita con exito\n");
                        contador = contador + 1;
                    }
                    break;
                case 4:
                    if (contador != 0){
                        asignatura1.eximirseAsignatura();
                    }
                    else if (contador == 0){
                        System.out.print("Debes ingresar una asignatura primero.\n");
                    }
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    System.exit(0);
            }
        }
    }
}