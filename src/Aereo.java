public class Aereo extends Vehiculo {
    private final int nAsientos;
    static private String regex = "^[A-Za-z]{4}[0-9]{6}$";

    public Aereo(String matricula, String modelo, int nAsientos)
     throws Exception {
        super(matricula, modelo, regex);
        if (nAsientos < 0){
            throw new Exception("Error en el número de asientos");
        }
        this.nAsientos = nAsientos;
    }

    @Override
    public String toString() {
        return "Matrícula: " + super.getMatricula() + " , Modelo: " +
         super.getModelo() + ", Número de asientos: " + nAsientos;
    }

}
