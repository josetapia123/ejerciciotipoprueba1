package com.mycompany.ejerciciotipopruebajosetapia;

/**
 *
 * @author tapia
 */
import java.util.Scanner;
public class Asignatura {
    Scanner input = new Scanner(System.in);
    private String codigoAsignatura;
    private String nombreAsignatura;
    private String nombreEstudiante;
    private String docenteDicta;
    private Float nota1;
    private Float nota2;
    private Float nota3;

    public Asignatura(String codigoAsignatura, String nombreAsignatura, String nombreEstudiante, String docenteDicta, Float nota1, Float nota2, Float nota3) {
        this.codigoAsignatura = codigoAsignatura;
        this.nombreAsignatura = nombreAsignatura;
        this.nombreEstudiante = nombreEstudiante;
        this.docenteDicta = docenteDicta;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public Asignatura() {
    }

    public String getCodigoAsignatura() {
        return codigoAsignatura;
    }

    public void setCodigoAsignatura(String codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getDocenteDicta() {
        return docenteDicta;
    }

    public void setDocenteDicta(String docenteDicta) {
        this.docenteDicta = docenteDicta;
    }

    public Float getNota1() {
        return nota1;
    }

    public void setNota1(Float nota1) {
        this.nota1 = nota1;
    }

    public Float getNota2() {
        return nota2;
    }

    public void setNota2(Float nota2) {
        this.nota2 = nota2;
    }

    public Float getNota3() {
        return nota3;
    }

    public void setNota3(Float nota3) {
        this.nota3 = nota3;
    }
    
    public float calcularNotaPresentacion() {
    return nota1*0.3f + nota2*0.3f + nota3*0.4f;
    }
    
    public void eximirseAsignatura(){
        if (calcularNotaPresentacion() >= 5){
            System.out.println("El estudiante " + nombreEstudiante + "se ha eximido con nota " + calcularNotaPresentacion());
        }
        else if (calcularNotaPresentacion() < 5){
            System.out.println("El estudiante " + nombreEstudiante + " no se ha eximido, por ende necesita dar el examen." + "(nota: " + calcularNotaPresentacion()+")");
            
            System.out.print("Ingrese la nota del examen: ");
            float notaExamen = input.nextFloat();
            input.nextLine();
            
            if (calcularNotaPresentacion()*0.6 + notaExamen*0.4 < 4){
                System.out.println("Se ha reprobado el ramo con nota " + (calcularNotaPresentacion()*0.6 + notaExamen*0.4));
            }
            else if (calcularNotaPresentacion()*0.6 + notaExamen*0.4 >= 4){
                System.out.println("Se ha aprobado el ramo con nota " + (calcularNotaPresentacion()*0.6 + notaExamen*0.4));
            }
        }
    }
}