public class Helicoptero extends Aereo {
    private int nHelices;

    public Helicoptero(String matricula, String modelo, int nAsientos, int nHelices)
     throws Exception {
        super(matricula, modelo, nAsientos);
        if (nHelices<0){
            throw new Exception("Error en el número de helices");
        }
        this.nHelices = nHelices;
    }

    public int getnHelices() {
        return nHelices;
    }
    public void setnHelices(int nHelices) {
        this.nHelices = nHelices;
    }

    @Override
    public String toString() {
        return super.toString() + " Número de helices:  " + nHelices;
    }
}
