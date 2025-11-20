package game;

public class Motor extends Vozilo implements Ekonomican {
    private double kubikaza;
    
    public Motor(String id, int maxSpeed, double kubikaza) {
        super(id, maxSpeed);
        this.kubikaza = kubikaza;
    }
    
    @Override
    public double izracunajVrijemeDostave(double udaljenostKm) {
        double prosecnaBrzina = maxSpeed;
        return (udaljenostKm / prosecnaBrzina) * 60;
    }
    
    @Override
    public double potrosnjaPoKm() {
        return 3.5 / 100;
    }
    
    @Override
    public void info() {
        super.info();
        System.out.println(kubikaza);
    }
}

