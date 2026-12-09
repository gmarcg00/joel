package com.example.chucknorris_retrofit_sql;

import com.google.gson.annotations.SerializedName;

public class

FraseChuck {
    private String idChiste;

    private String chiste;

    private String fechaCreacion;

    public FraseChuck(String idChiste, String chiste, String fechaCreacion) {
        this.idChiste = idChiste;
        this.chiste = chiste;
        this.fechaCreacion = fechaCreacion;
    }

    public String getIdChiste() {
        return idChiste;
    }

    public void setIdChiste(String idChiste) {
        this.idChiste = idChiste;
    }

    public String getChiste() {
        return chiste;
    }

    public void setChiste(String chiste) {
        this.chiste = chiste;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
