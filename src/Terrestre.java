public abstract class Terrestre extends Vehiculo{
    private final int nRuedas;
    static private String regex = "[0-9]{4}[a-z A-Z]{3}$";

    
    public Terrestre(String matricula, String modelo, int nRuedas)throws Exception {
        super(matricula, modelo, regex);
        if(nRuedas>0){
            this.nRuedas = nRuedas;
        }else{
            throw new Exception("Error en el número de ruedas");
        }
      
    }

    @Override
    public String toString() {
        return "Terrestre [nRuedas=" + nRuedas + "Matrícula: " + super.getMatricula() +
        ", Modelo " + super.getModelo() + "]";
    }

    
   





}
