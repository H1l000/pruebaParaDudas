public class Avion extends Aereo{
    private double tMax;

    public Avion(String matricula, String modelo, int nAsientos, double tMax) 
    throws Exception {
        super(matricula, modelo, nAsientos);
        if (tMax > 0)
        this.tMax = tMax;
        else throw new Exception("Error en el tiempo de vuelo");
    }

    public double gettMax() {
        return tMax;
    }
    public void settMax(double tMax) {
        this.tMax = tMax;
    }

    @Override
    public String toString() {
        return super.toString() + " tMax: " + tMax;
    }
}
