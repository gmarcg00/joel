package ej;

import java.util.ArrayList;
import java.util.Random;

public class Robot implements Runnable{
	
	private int id;
	private int muestras;
	private int numeroMinimoMuestras;
	private Random random;
	private int muestraAleatoria;
	private int numeroExpedicion;
	private InfoRobot informe;
	private ArrayList<ExpedicionRobot> expediciones;

	public Robot(int id, int muestras, int numeroMinimoMuestras) {
		this.id = id;
		this.muestras = muestras;
		this.numeroMinimoMuestras = numeroMinimoMuestras;
		random = new Random();
		expediciones = new ArrayList<>();
	}

	public int getId() {
		return id;
	}
	
	public InfoRobot getInforme() {
		return informe;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getMuestras() {
		return muestras;
	}

	public void setMuestras(int muestras) {
		this.muestras = muestras;
	}

	public int getNumeroMinimoMuestras() {
		return numeroMinimoMuestras;
	}

	public void setNumeroMinimoMuestras(int numeroMinimoMuestras) {
		this.numeroMinimoMuestras = numeroMinimoMuestras;
	}

	@Override
	public void run() {
		while (muestras < numeroMinimoMuestras) {
			muestraAleatoria = random.nextInt(1,5);
			muestras = muestras + muestraAleatoria;
			numeroExpedicion++;
			ExpedicionRobot expedicion = new ExpedicionRobot(numeroExpedicion,muestraAleatoria,muestras);
			expediciones.add(expedicion);
			
			//mostrarDatosExpedicion();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		informe = new InfoRobot(id,expediciones);
	}
	
	public ArrayList<ExpedicionRobot> getListaExpediciones() {
	    return this.expediciones;
	}
	
	private void mostrarDatosExpedicion() {
		System.out.println("Robot: " + id + " ,Expedicion: " + numeroExpedicion + " ,MuestrasRecogidas: " + muestraAleatoria + " ,MuestrasTotales: " + muestras);
		
	}

}
