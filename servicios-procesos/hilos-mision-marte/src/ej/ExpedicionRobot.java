package ej;

public class ExpedicionRobot {
	
	private int numeroExpedicion;
	private int muestraAleatoria;
	private int muestras;

	public ExpedicionRobot(int numeroExpedicion, int muestraAleatoria, int muestras) {
		this.numeroExpedicion = numeroExpedicion;
		this.muestraAleatoria = muestraAleatoria;
		this.muestras = muestras;
	}

	public int getNumeroExpedicion() {
		return numeroExpedicion;
	}

	public void setNumeroExpedicion(int numeroExpedicion) {
		this.numeroExpedicion = numeroExpedicion;
	}

	public int getMuestraAleatoria() {
		return muestraAleatoria;
	}

	public void setMuestraAleatoria(int muestraAleatoria) {
		this.muestraAleatoria = muestraAleatoria;
	}

	public int getMuestras() {
		return muestras;
	}

	public void setMuestras(int muestras) {
		this.muestras = muestras;
	}

}
