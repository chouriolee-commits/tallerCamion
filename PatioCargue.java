import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PatioCargue {

    private Pila<Camion> patio;
    private List<Camion> despachados;
    private static final int CAPACIDAD = 8;

    public PatioCargue() {
        this.patio = new Pila<>(CAPACIDAD);
        this.despachados = new ArrayList<>();
    }

    public void registrarIngreso(Camion camion) throws Exception {
        if (patio.estaLlena()) {
            throw new Exception("Patio lleno: el camión " + camion.getPlaca() + " debe esperar fuera del patio.");
        }
        for (int i = 0; i < patio.size(); i++) {
            if (patio.getElemento(i).getPlaca().equalsIgnoreCase(camion.getPlaca())) {
                throw new Exception("La placa " + camion.getPlaca() + " ya está registrada en el patio.");
            }
        }
        patio.push(camion);
    }

    public Camion despachar() throws Exception {
        Camion camion = patio.pop();
        camion.setHoraSalida(LocalDateTime.now());
        despachados.add(camion);
        return camion;
    }

    public Camion consultarSiguiente() throws Exception {
        return patio.peek();
    }

    public void listarPatio() throws Exception {
        if (patio.isEmpty()) {
            throw new Exception("El patio está vacío.");
        }
        for (int i = patio.size() - 1; i >= 0; i--) {
            System.out.println((patio.size() - i) + ". " + patio.getElemento(i));
        }
    }

    public String ocupacion() {
        return "Camiones en patio: " + patio.size() + " | Espacios disponibles: " + (CAPACIDAD - patio.size());
    }

    public void generarReporte() {
        if (despachados.isEmpty()) {
            System.out.println("No hay camiones despachados en esta sesión.");
            return;
        }
        System.out.println("\n===== REPORTE DE DESPACHOS =====");
        int totalBultos = 0;
        for (Camion c : despachados) {
            System.out.println("Placa: " + c.getPlaca() +
                    " | Conductor: " + c.getConductor() +
                    " | Bultos: " + c.getBultosCargados() +
                    " | Destino: " + c.getDestino() +
                    " | Tiempo en patio: " + c.tiempoEnPatio());
            totalBultos += c.getBultosCargados();
        }
        System.out.println("--------------------------------");
        System.out.println("Total camiones despachados: " + despachados.size());
        System.out.println("Total bultos despachados: " + totalBultos);

        // Totales por destino
        String[] destinos = {"Bogotá", "Bucaramanga", "Villavicencio"};
        for (String destino : destinos) {
            int bultosPorDestino = 0;
            for (Camion c : despachados) {
                if (c.getDestino().equalsIgnoreCase(destino)) {
                    bultosPorDestino += c.getBultosCargados();
                }
            }
            System.out.println("Bultos despachados a " + destino + ": " + bultosPorDestino);
        }
        System.out.println("================================\n");
    }

    public boolean patioVacio() {
        return patio.isEmpty();
    }
}
