package ej;

import java.util.ArrayList;

public class InfoRobot {
	
	private int id;
	private ArrayList<ExpedicionRobot> expediciones;

	public InfoRobot(int id, ArrayList<ExpedicionRobot> expediciones) {
		this.id = id;
		this.expediciones = expediciones;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public ArrayList<ExpedicionRobot> getExpediciones() {
		return expediciones;
	}
	

}
