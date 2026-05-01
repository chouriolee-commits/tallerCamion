import java.time.LocalDateTime;

public class Camion {

    // atributos
    private String placa;
    private String conductor;
    private int bultosCargados;
    private String destino;
    private LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;

    // constructor

    public Camion(String placa, String conductor, int bultosCargados, String destino) {

    this.placa = placa;
    this.conductor = conductor;
    this.bultosCargados = bultosCargados;
    this.destino = destino;
    this.horaIngreso = LocalDateTime.now(); //metodo especial que trae la fecha y hora del pc local
    this.horaSalida = null;
}


    // metodos getters y setters
    public String getPlaca() {
        return placa;
    }

    public String getConductor() {
        return conductor;
    }

    public int getBultosCargados() {
        return bultosCargados;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getHoraIngreso() {
        return horaIngreso;
    }

    public LocalDateTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalDateTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    // metodo especial: calcula cuánto tiempo estuvo en el patio
    public String tiempoEnPatio() {
        if (horaSalida == null)
            return "Aún en patio";

        // java.time.Duration.between: calcula la diferencia entre dos momentos.
        // Parámetros: el momento de inicio y el momento de fin. Devuelve: un objeto
        // Duration que representa esa diferencia.

        // .getSeconds(): convierte toda la diferencia a segundos totales. ej: 1 hora y
        // 30 min -> devuelve 5400s

        long segundos = java.time.Duration.between(horaIngreso, horaSalida).getSeconds();

        // String.format("%02d:%02d:%02d", ...)
        // ¿Qué hace? Construye un texto con formato fijo.
        // %02d significa: número entero, mínimo 2 dígitos, rellena con cero si falta.
        // Ejemplo: el número 7 se escribe como 07.

        // segundos / 3600 → divide entre 3600 para sacar las horas
        // (segundos % 3600) / 60 → el residuo de las horas, dividido 60, da los minutos
        // segundos % 60 → el residuo final son los segundos sobrantes

        return String.format("%02d:%02d:%02d", segundos / 3600, (segundos % 3600) / 60, segundos % 60);

    }

    //muestra datos del camión en consola

//%s  → hueco para texto
//%d  → hueco para número entero
//%02d → hueco para número entero con 2 dígitos mínimo

    @Override
    public String toString(){
        return String.format("Placa: % | Conductor: %s | Bultos: %d | Destino: %s | Ingreso: %s", placa, conductor, bultosCargados,destino,horaIngreso);
    }

}
