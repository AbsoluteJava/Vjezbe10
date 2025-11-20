package game;

public class Bicikl extends Vozilo implements Ekonomican{
	private int brzinaBicikla;
		
	public Bicikl(String id, int brzinaBicikla, int maxSpeed) {
		super (id, maxSpeed);
		this.brzinaBicikla = brzinaBicikla;
		
	}
	@Override
    public double izracunajVrijemeDostave(double udaljenostKm) {
        double brzinaBicikla = maxSpeed;
        return (udaljenostKm / brzinaBicikla) * 60;
    }
    
    @Override
    public void info() {
        super.info();
        System.out.println(brzinaBicikla);
    }
}
