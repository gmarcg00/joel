package com.example.repaso_navegaciones_viewreciclar;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Persona implements Parcelable {

    private String nombre;
    private int edad;
    private String numero;

    public Persona(String nombre, int edad, String numero) {
        this.nombre = nombre;
        this.edad = edad;
        this.numero = numero;
    }

    protected Persona(Parcel in) {
        nombre = in.readString();
        edad = in.readInt();
        numero = in.readString();
    }

    public static final Creator<Persona> CREATOR = new Creator<Persona>() {
        @Override
        public Persona createFromParcel(Parcel in) {
            return new Persona(in);
        }

        @Override
        public Persona[] newArray(int size) {
            return new Persona[size];
        }
    };

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int flags) {
        parcel.writeString(nombre);
        parcel.writeInt(edad);
        parcel.writeString(numero);
    }
}
