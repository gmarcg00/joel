package ej;

import java.util.ArrayList;

public class MisionMarte {

	public static void main(String[] args) {
		System.out.println("Ejecuta");
		
		int numeroRobots = Integer.parseInt(args[0]);
		int numeroMuestras  = Integer.parseInt(args[1]);
		
		Robot[] robots = new Robot[numeroRobots];
        Thread[] hilos = new Thread[numeroRobots];
		
        
        //Bucle crear robots e hilos
        for(int i = 0; i < numeroRobots; i++) {
            robots[i] = new Robot(i + 1, 0, numeroMuestras);
            hilos[i] = new Thread(robots[i]);
            hilos[i].start();
        }
		
		//Bucle para que terminen todos los hilos para continuar
		for (int i = 0; i < numeroRobots; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
		
		ArrayList<InfoRobot> listaInfoRobot = new ArrayList<>();

	    for (int i = 0; i < numeroRobots; i++) {
	    	listaInfoRobot.add(robots[i].getInforme());
	    }

	    InformeMision informe = new InformeMision(numeroRobots,numeroMuestras,listaInfoRobot);

	    informe.mostrarInforme();
	}

}
