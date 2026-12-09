package com.example.cochehomer;

public class Vehiculo3Ruedas extends Vehiculo{
    private boolean ruedaDeRepuesto;
    private boolean kitReparacionDePinchazos;
    public Vehiculo3Ruedas(String nombre, int numeroDeRuedas, ColorVehiculo color, boolean multiplesBocinas, String matricula, String imagen, boolean ruedaDeRepuesto, boolean kitReparacionDePinchazos) {
        super(nombre, numeroDeRuedas, color, multiplesBocinas, matricula, imagen);
        this.ruedaDeRepuesto = ruedaDeRepuesto;
        this.kitReparacionDePinchazos = kitReparacionDePinchazos;
    }
}
