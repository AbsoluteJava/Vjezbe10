package game;

public abstract class Vozilo {
	protected String id;
	protected int maxSpeed;
	
	public Vozilo(String id, int maxSpeed) {
		this.id = id;
		this.maxSpeed = maxSpeed;
	}
	public void info() {
		System.out.println("ID: " + id + "MaxSpeed:" + maxSpeed);
		
	}
	public abstract double izracunajVrijemeDostave(double udaljenostKm);
	
}



