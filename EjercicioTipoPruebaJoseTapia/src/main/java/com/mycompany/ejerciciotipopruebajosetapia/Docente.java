package com.mycompany.ejerciciotipopruebajosetapia;

/**
 *
 * @author tapia
 */
public class Docente {
    private String rutD;
    private Integer nroD;
    private String nombreD;
    private String fechaIngresoD;
    private String sedeD;

    public Docente(String rutD, Integer nroD, String nombreD, String fechaIngresoD, String sedeD) {
        this.rutD = rutD;
        this.nroD = nroD;
        this.nombreD = nombreD;
        this.fechaIngresoD = fechaIngresoD;
        this.sedeD = sedeD;
    }

    public Docente() {
    }

    public String getRutD() {
        return rutD;
    }

    public void setRutD(String rutD) {
        this.rutD = rutD;
    }

    public Integer getNroD() {
        return nroD;
    }

    public void setNroD(Integer nroD) {
        this.nroD = nroD;
    }

    public String getNombreD() {
        return nombreD;
    }

    public void setNombreD(String nombreD) {
        this.nombreD = nombreD;
    }

    public String getFechaIngresoD() {
        return fechaIngresoD;
    }

    public void setFechaIngresoD(String fechaIngresoD) {
        this.fechaIngresoD = fechaIngresoD;
    }

    public String getSedeD() {
        return sedeD;
    }

    public void setSedeD(String sedeD) {
        this.sedeD = sedeD;
    }
}