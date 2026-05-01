import java.util.Scanner;

public class MenuPrincipal {

    private static PatioCargue patio = new PatioCargue();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.println("=== SISTEMA DE GESTIÓN COOPARROZ CASANARE ===");
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            ejecutarOpcion(opcion);
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Registrar ingreso de camión");
        System.out.println("2. Despachar siguiente camión");
        System.out.println("3. Consultar siguiente en salir");
        System.out.println("4. Listar patio completo");
        System.out.println("5. Capacidad y ocupación");
        System.out.println("6. Reporte de despachos");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrarIngreso();
            case 2 -> despacharCamion();
            case 3 -> consultarSiguiente();
            case 4 -> listarPatio();
            case 5 -> System.out.println(patio.ocupacion());
            case 6 -> patio.generarReporte();
            case 7 -> System.out.println("Cerrando sistema COOPARROZ. ¡Hasta luego!");
            default -> System.out.println("Opción inválida. Intente de nuevo.");
        }
    }

    private static void registrarIngreso() {
        try {
            System.out.print("Placa (ej. WXY458): ");
            String placa = sc.nextLine().trim().toUpperCase();

            System.out.print("Conductor: ");
            String conductor = sc.nextLine().trim();

            System.out.print("Bultos cargados (1-700): ");
            int bultos = Integer.parseInt(sc.nextLine().trim());
            if (bultos < 1 || bultos > 700) {
                System.out.println("Error: los bultos deben estar entre 1 y 700.");
                return;
            }

            System.out.print("Destino: ");
            String destino = sc.nextLine().trim();

            Camion camion = new Camion(placa, conductor, bultos, destino);
            patio.registrarIngreso(camion);
            System.out.println("Camión " + placa + " registrado exitosamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: ingrese un número válido para los bultos.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void despacharCamion() {
        try {
            Camion despachado = patio.despachar();
            System.out.println("\nCamión despachado:");
            System.out.println(despachado);
            System.out.println("Tiempo en patio: " + despachado.tiempoEnPatio());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void consultarSiguiente() {
        try {
            Camion siguiente = patio.consultarSiguiente();
            System.out.println("\nSiguiente en salir:");
            System.out.println(siguiente);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listarPatio() {
        try {
            System.out.println("\n=== CAMIONES EN EL PATIO (tope → fondo) ===");
            patio.listarPatio();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
