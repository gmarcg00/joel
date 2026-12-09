package com.example.cochehomer;

public class Vehiculo4Ruedas extends Vehiculo{

    private boolean ruedaDeRepuesto;
    private boolean kitReparacionDePinchazos;
    private boolean burbujaParaNiños;
    private boolean portaVasosGigante;

    public Vehiculo4Ruedas(String nombre, int numeroDeRuedas, ColorVehiculo color, boolean multiplesBocinas, String matricula, String imagen, boolean ruedaDeRepuesto, boolean kitReparacionDePinchazos, boolean burbujaParaNiños, boolean portavasosGigante) {
        super(nombre, numeroDeRuedas, color, multiplesBocinas, matricula, imagen);
        this.ruedaDeRepuesto = ruedaDeRepuesto;
        this.kitReparacionDePinchazos = kitReparacionDePinchazos;
        this.burbujaParaNiños = burbujaParaNiños;
        this.portaVasosGigante = portavasosGigante;
    }
}
