package ej;

import java.util.ArrayList;

public class InformeMision {
	
	private int numeroRobots;
	private int numeroMuestrasMinimo;
	private ArrayList<InfoRobot> listaInfoRobot;
	
	public InformeMision(int numeroRobots, int numeroMuestrasMinimo, ArrayList<InfoRobot> listaInfoRobot) {
		this.numeroRobots = numeroRobots;
		this.numeroMuestrasMinimo = numeroMuestrasMinimo;
		this.listaInfoRobot = listaInfoRobot;
	}

	public int getNumeroRobots() {
		return numeroRobots;
	}

	public void setNumeroRobots(int numeroRobots) {
		this.numeroRobots = numeroRobots;
	}

	public int getNumeroMuestrasMinimo() {
		return numeroMuestrasMinimo;
	}

	public void setNumeroMuestrasMinimo(int numeroMuestrasMinimo) {
		this.numeroMuestrasMinimo = numeroMuestrasMinimo;
	}

	public ArrayList<InfoRobot> getListaInfoRobot() {
		return listaInfoRobot;
	}

	public void setListaInfoRobot(ArrayList<InfoRobot> listaInfoRobot) {
		this.listaInfoRobot = listaInfoRobot;
	}

	public void mostrarInforme() {
		System.out.println("Informe de la mision");

        System.out.println("Numero de robots: " + numeroRobots);

        System.out.println("Numero minimo de muestras: " + numeroMuestrasMinimo);

        System.out.println("Resultados de la expedicion");

        for (InfoRobot info : listaInfoRobot) {
        	System.out.println("-----------------------");
        	System.out.println("Robot: " + info.getId());
        	for(ExpedicionRobot expedicion : info.getExpediciones()) {
        		System.out.println("|Numero expedicion: " + expedicion.getNumeroExpedicion() + " |Numero muestra extraida: " + expedicion.getMuestraAleatoria() + " |Numero muestras totales: " + expedicion.getMuestras());
        	}
        }
        
        System.out.println("-----------------------");
        System.out.println("Clasificación");
        
        for(int i = 0; i < listaInfoRobot.size() - 1; i++) {
        	for(int j = i+1; j< listaInfoRobot.size(); j++) {
        		if(listaInfoRobot.get(i).getExpediciones().size() > listaInfoRobot.get(j).getExpediciones().size()) {
        			InfoRobot aux = listaInfoRobot.get(i);
        			listaInfoRobot.set(i, listaInfoRobot.get(j));
        			listaInfoRobot.set(j, aux);
        		}
        	}
        }
        
        for(int i = 0; i < listaInfoRobot.size() - 1; i++) {
        	for(int j = i+1; j< listaInfoRobot.size(); j++) {
        		if(listaInfoRobot.get(i).getExpediciones().size() == listaInfoRobot.get(j).getExpediciones().size() && listaInfoRobot.get(i).getId() > listaInfoRobot.get(j).getId()) {
        			InfoRobot aux = listaInfoRobot.get(i);
        			listaInfoRobot.set(i, listaInfoRobot.get(j));
        			listaInfoRobot.set(j, aux);
        		}
        	}
        }
        
        
        
        for(int i = 0 ; i < listaInfoRobot.size(); i++) {
        	System.out.println("Posicion: " + (i+1) + " | Robot: " + listaInfoRobot.get(i).getId());
        }
        
	}
}
	
