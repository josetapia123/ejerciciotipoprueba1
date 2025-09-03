package com.mycompany.ejerciciotipopruebajosetapia;

/**
 *
 * @author tapia
 */
public class Estudiante {
    private String rutE;
    private String nombreE;
    private Integer edadE;
    private String fechaNacE;

    public Estudiante(String rutE, String nombreE, Integer edadE, String fechaNacE) {
        this.rutE = rutE;
        this.nombreE = nombreE;
        this.edadE = edadE;
        this.fechaNacE = fechaNacE;
    }

    public Estudiante() {
    }

    public String getRutE() {
        return rutE;
    }

    public void setRutE(String rutE) {
        this.rutE = rutE;
    }

    public String getNombreE() {
        return nombreE;
    }

    public void setNombreE(String nombreE) {
        this.nombreE = nombreE;
    }

    public Integer getEdadE() {
        return edadE;
    }

    public void setEdadE(Integer edadE) {
        this.edadE = edadE;
    }

    public String getFechaNacE() {
        return fechaNacE;
    }

    public void setFechaNacE(String fechaNacE) {
        this.fechaNacE = fechaNacE;
    }
}