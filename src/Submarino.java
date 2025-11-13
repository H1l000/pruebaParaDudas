public class Submarino extends Acuatico {
    private double profundidadMaxima;

    public Submarino(String matricula, String modelo, float metrosEslora,
     double profundidadMaxima) throws Exception {
        super(matricula, modelo, metrosEslora);
        this.profundidadMaxima = profundidadMaxima;
    }

    public double getProfundidadMaxima() {
        return profundidadMaxima;
    }

    public void setProfundidadMaxima(double profundidadMaxima) {
        this.profundidadMaxima = profundidadMaxima;
    }

    @Override
    public String toString() {
        return super.toString() + " ProfundidadMaxima: " +  profundidadMaxima;
    }

    
}
