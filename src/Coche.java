public class Coche extends Terrestre{
    private boolean aireAcondicionado;

    public Coche(String matricula, String modelo, int numRuedas, boolean aireAcondicionado)
    throws Exception {
        super(matricula, modelo, numRuedas);
        this.aireAcondicionado = aireAcondicionado;
    }
    @Override
    public String toString() {
        return super.toString() + ", Aire acondicionado " +
        ((aireAcondicionado) ? "Sí" : "No");
    }
    
}