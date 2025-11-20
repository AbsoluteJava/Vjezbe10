package game;

public class Automobil extends Vozilo {
    private int brojSedista;
    
    public Automobil(String id, int maxBrzina, int brojSedista) {
        super(id, maxBrzina);
        this.brojSedista = brojSedista;
    }
    
    @Override
    public double izracunajVrijemeDostave(double udaljenostKm) {
        double prosecnaBrzina = maxSpeed;
        return (udaljenostKm / prosecnaBrzina) * 60;
    }
    
    @Override
    public void info() {
        super.info();
        System.out.println(brojSedista);
    }
}
