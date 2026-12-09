package com.example.chucknorris_retrofit_sql;


import com.google.gson.annotations.SerializedName;

public class FraseChuckApi {
    @SerializedName("id")
    private String idChiste;

    @SerializedName("value")
    private String chiste;

    @SerializedName("created_at")
    private String fechaCreacion;

    public FraseChuckApi(String idChiste, String chiste, String fechaCreacion) {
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

    @Override
    public String toString() {
        return "FraseChuck{" +
                "idChiste='" + idChiste + '\'' +
                ", chiste='" + chiste + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
