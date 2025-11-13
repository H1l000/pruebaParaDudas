import java.util.ArrayList;
import java.util.List;

public class Main {
    static List<Vehiculo> vehiculos;

    public static void main(String[] args) {
        vehiculos = new ArrayList<>();

        int opcion = 0;
        do {
            imprimeMenu();
            opcion = Utils.validaInt("Introduce el número de ruedas: ");
            Utils.sc.nextLine();
            switch (opcion) {
                case 1 : anyadevehiculo();
                break;
                case 2: mostrarLista();
                break;
            }
        } while (opcion != 0);
    }


    public static void imprimeMenu() {
        System.out.println(
                "-------------------\n" +
                        "1. Añadir vehiculo\n" +
                        "2. Mostrar lista de vehículos\n" +
                        "3. Mostrar vehiculo concreto\n" +
                        "4. Eliminar vehiculo\n" +
                        "0. Salir\n" +
                        "-------------------"
        );
    }

    public static void anyadevehiculo() {
        int eleccion;
        do{
            System.out.println("¿Añadir coche(1) o moto(2)?");
            eleccion = Utils.validaInteger();
            if (eleccion == 1)
            anyadeCoche();
            else if (eleccion == 2)
            anyadeCoche();
        } while (eleccion != 1 || eleccion != 2);

    }

    public static void anyadeCoche() {
        try {
            vehiculos.add(new Coche(
                    Utils.validaString("Introduce la matrícula: "),
                    Utils.validaString("Introduce el modelo: "),
                    Utils.validaInt("Introduce el número de ruedas: "),
                    Utils.validaBool("¿Tiene aire acondicionado? (1. Sí) (0. No) ")
            ));
        } catch (Exception e) {
            System.out.println("ERROR DE CREACION (MATRÍCULA)");
        }
    }

    public static void anyadeMoto() {
        try {
            vehiculos.add(new Moto(
                    Utils.validaString("Introduce la matrícula: "),
                    Utils.validaString("Introduce el modelo: "),
                    Utils.validaInt("Introduce el número de ruedas: "),
                    Utils.validaString("Introduce el color")
            ));
        }catch (Exception e){
            System.out.println("ERROR DE CREACIÓN (MATRÍCULA)");
        }
    }

    public static void mostrarLista() {
        System.out.println("        **********       ");
        for (int i = 0; i < vehiculos.size(); i++) {
            System.out.println((i + 1) + ". " + vehiculos.get(i).toString());
        }
    }
    
}