package com.mycompany.ejerciciotipopruebajosetapia;

/**
 *
 * @author tapia
 */
public class Sede {
    private Integer nroSede;
    private String nombreSede;
    private String comunaSede;

    public Sede() {
    }

    public Sede(Integer nroSede, String nombreSede, String comunaSede) {
        this.nroSede = nroSede;
        this.nombreSede = nombreSede;
        this.comunaSede = comunaSede;
    }

    public Integer getNroSede() {
        return nroSede;
    }

    public void setNroSede(Integer nroSede) {
        this.nroSede = nroSede;
    }

    public String getNombreSede() {
        return nombreSede;
    }

    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    public String getComunaSede() {
        return comunaSede;
    }

    public void setComunaSede(String comunaSede) {
        this.comunaSede = comunaSede;
    }
}