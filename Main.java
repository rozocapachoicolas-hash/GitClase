
import java.util.Scanner;

public class Main
 {

    static Scanner leer = new Scanner(System.in);

    static char[][] parqueadero = new char[5][5];
    static String[] placas = new String[25];

    public static void main(String[] args) {

        inicializarParqueadero();

        int opcion;

        do {
            System.out.println("\n== PARQUEADERO ==");
            System.out.println("1. Registrar vehiculo");
            System.out.println("2. Asignar espacio");
            System.out.println("3. Visualizar parqueadero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {

                case 1:
                    registrarVehiculo();
                    break;

                case 2:
                    asignarEspacio();
                    break;

                case 3:
                    mostrarParqueadero();
                    break;

                case 4:
                    System.out.println("Gracias por utilizar el parqueadero.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 4);
    }

    // Inicializar parqueadero
    public static void inicializarParqueadero() {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                parqueadero[i][j] = 'L';
            }
        }
    }

    // Registrar vehiculo
    public static void registrarVehiculo() {

        System.out.println("\n== REGISTRAR VEHICULO ==");

        System.out.print("Ingrese la placa: ");
        String placa = leer.nextLine();

        System.out.print("Tipo de vehiculo (A: Automovil / M: Motocicleta): ");
        char tipo = leer.nextLine().toUpperCase().charAt(0);

        if (tipo != 'A' && tipo != 'M') {
            System.out.println("Tipo de vehiculo no valido.");
            return;
        }

        for (int i = 0; i < placas.length; i++) {

            if (placas[i] != null && placas[i].equalsIgnoreCase(placa)) {
                System.out.println("El vehiculo ya esta registrado.");
                return;
            }
        }

        for (int i = 0; i < placas.length; i++) {

            if (placas[i] == null) {
                placas[i] = placa;
                System.out.println("Vehiculo registrado correctamente.");
                return;
            }
        }

        System.out.println("No hay espacio para registrar mas vehiculos.");
    }

}
