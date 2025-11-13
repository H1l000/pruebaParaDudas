public class Barco extends Acuatico{
    private boolean motor;

    public Barco(String matricula, String modelo, float metrosEslora, boolean motor)
     throws Exception {
        super(matricula, modelo, metrosEslora);
        this.motor = motor;
    }

    public boolean isMotor() {
        return motor;
    }
    public void setMotor(boolean motor) {
        this.motor = motor;
    }

    @Override
    public String toString() {
        return super.toString() + " Motor: " + (motor ? "Sí" : "No");
    }

    
    
}
