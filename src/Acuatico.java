public class Acuatico extends Vehiculo {
    private final float metrosEslora;
    static private String regex = "[a-zA-Z]{3,10}";
    
    public Acuatico(String matricula, String modelo, float metrosEslora) throws Exception{
        super(matricula, modelo, regex);
        this.metrosEslora = metrosEslora;
    }

    @Override
    public String toString() {
        return "submarino [metrosEslora=" + metrosEslora + "]";
    }

}