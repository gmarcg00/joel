package com.example.cochehomer;

public class Vehiculo {
    protected String nombre;
    protected int numeroDeRuedas;
    protected ColorVehiculo color;
    protected boolean multiplesBocinas;
    protected String matricula;

    protected String imagen;

    public Vehiculo(String nombre, int numeroDeRuedas, ColorVehiculo color, boolean multiplesBocinas, String matricula, String imagen) {
        this.nombre = nombre;
        this.numeroDeRuedas = numeroDeRuedas;
        this.color = color;
        this.multiplesBocinas = multiplesBocinas;
        this.matricula = matricula;
        this.imagen = imagen;
    }
}
