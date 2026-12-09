package com.example.pokedex;

public class Pokemon {

    private int id;
    private String nombre;
    private int altura;
    private int peso;

    private String nota;

    public Pokemon(int id, String nombre, int altura, int peso) {
        this.id = id;
        this.nombre = nombre;
        this.altura = altura;
        this.peso = peso;
        this.nota = null;
    }

    public Pokemon(int id, String nombre, int altura, int peso, String nota) {
        this.id = id;
        this.nombre = nombre;
        this.altura = altura;
        this.peso = peso;
        this.nota = nota;
    }

    public String getNota() {return nota;}

    public void setNota(String nota) {this.nota = nota;}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public String getInfo()  {
        return "ID Pokemon: %s Nombre: %s Altura: %s Peso: %s".formatted(id,nombre,altura,peso);
    }
}
