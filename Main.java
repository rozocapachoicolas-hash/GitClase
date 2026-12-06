
import java.util.Scanner;

public class Main {

    static Scanner leer = new Scanner(System.in);

    static char[][] parqueadero = new char[5][5];
    static String[] placas = new String[25];

    public static void main(String[] args) {
        
        // Parte de Estudiante 1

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

    // Parte de Estudiante 2

    // Asignar espacio
    public static void asignarEspacio() {

        System.out.println("\n== ASIGNAR ESPACIO ==");

        System.out.print("Ingrese la placa del vehiculo: ");
        String placa = leer.nextLine();

        int posicion = -1;

        for (int i = 0; i < placas.length; i++) {

            if (placas[i] != null && placas[i].equalsIgnoreCase(placa)) {
                posicion = i;
                break;
            }
        }

        if (posicion == -1) {
            System.out.println("Vehiculo no registrado.");
            return;
        }

        if (posicion / 5 < 5 && parqueadero[posicion / 5][posicion % 5] != 'L') {
            System.out.println("El vehiculo ya tiene un espacio asignado.");
            return;
        }

        System.out.print("Ingrese la fila (1-5): ");
        int fila = leer.nextInt();

        System.out.print("Ingrese la columna (1-5): ");
        int columna = leer.nextInt();
        leer.nextLine();

        if (fila < 1 || fila > 5 || columna < 1 || columna > 5) {
            System.out.println("Ubicacion no valida.");
            return;
        }

        if (parqueadero[fila - 1][columna - 1] != 'L') {
            System.out.println("El espacio esta ocupado.");
            return;
        }

        System.out.print("Tipo de vehiculo (A: Automovil / M: Motocicleta): ");
        char tipo = leer.nextLine().toUpperCase().charAt(0);

        if (tipo != 'A' && tipo != 'M') {
            System.out.println("Tipo de vehiculo no valido.");
            return;
        }

        parqueadero[fila - 1][columna - 1] = tipo;

        // Relacionar la placa con el espacio asignado
        placas[posicion] = placa;

        System.out.println("Espacio asignado correctamente.");
    }

    // Visualizar parqueadero
    public static void mostrarParqueadero() {

        System.out.println("\n== ESTADO DEL PARQUEADERO ==");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("[" + parqueadero[i][j] + "] ");
            }
            System.out.println();
        }
    }

}
