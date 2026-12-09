package ej;

import java.io.File;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	
	private static Scanner escaner;

	public static void main(String[] args) {
		escaner = new Scanner(System.in);
		try {
			iniciarPrograma();
		} catch(InputMismatchException e) {
			System.out.println("Opcion no reconocida");
			System.exit(0);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	private static void iniciarPrograma() throws InputMismatchException, IOException {
		System.out.println("Seleccione una opcion");
		System.out.println("1. Salida a Fichero");
		System.out.println("2. Salida por Ventana");
		
		int numeroDeSalida = escaner.nextInt();
		if(numeroDeSalida <= 0) {
			throw new InputMismatchException();
		}
		
		System.out.println("Inserte el numero de robots que participaran");
		int numeroRobots = escaner.nextInt();
		if(numeroRobots <= 0) {
			throw new InputMismatchException();
		}
		
		System.out.println("Inserte el numero minimo de muestras que recogera cada robot");
		int numeroMuestras = escaner.nextInt();
		if(numeroMuestras <= 0) {
			throw new InputMismatchException();
		}
		String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        String classpath = System.getProperty("java.class.path");
        
		ProcessBuilder pb = new ProcessBuilder(javaBin,"-cp",classpath,"ej.MisionMarte",String.valueOf(numeroRobots),String.valueOf(numeroMuestras));		
		pb.inheritIO();
		Process proceso = pb.start(); 
	}

}
