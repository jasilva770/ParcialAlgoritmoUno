import java.time.*;
import java.time.format.DateTimeFormatter;
/**
 * Representa un tractocamión que ingresa al patio de cargue de COOPARROZ.
 * Inmutable en placa y conductor; horaSalida se asigna al despachar.
 */
public class Camion {
 
    private final String placa;
    private final String conductor;
    private final int bultosCargados;
    private final String destino;
    private final LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;
 
    public Camion(String placa, String conductor, int bultosCargados, String destino) {
        if (placa == null || !placa.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("Placa inválida: debe ser AAA999.");
        }
        if (conductor == null || conductor.trim().isEmpty()) {
            throw new IllegalArgumentException("Conductor obligatorio.");
        }
        if (bultosCargados < 1 || bultosCargados > 700) {
            throw new IllegalArgumentException("Bultos fuera de rango [1, 700].");
        }
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("Destino obligatorio.");
        }
        this.placa = placa.toUpperCase();
        this.conductor = conductor.trim();
        this.bultosCargados = bultosCargados;
        this.destino = destino.trim();
        this.horaIngreso = LocalDateTime.now();
        this.horaSalida = null;
    }
 
    public String getPlaca(){ 
        return placa; 
    }

    public String getConductor(){ 
        return conductor; 
    }
    public int getBultos(){ 
        return bultosCargados; 
    }
    public String getDestino(){ 
        return destino; 
    }
    public LocalDateTime getHoraIngreso(){ 
        return horaIngreso; 
    }
    public LocalDateTime getHoraSalida(){ 
        return horaSalida;
    }
 
    /** Asignada por PatioCargue al despachar; sólo se permite una vez. */
    public void marcarSalida() {
        if (this.horaSalida != null) {
            throw new IllegalStateException("Camión ya fue despachado.");
        }
        this.horaSalida = LocalDateTime.now();
    }
 
    /** Tiempo en patio en formato HH:MM:SS. Si aún no salió, calcula contra el ahora. */
    public String tiempoEnPatio() {
        LocalDateTime fin = (horaSalida != null) ? horaSalida : LocalDateTime.now();
        Duration duration = Duration.between(horaIngreso, fin);
        
        long totalSegundos = duration.getSeconds();
        
        // Manejar caso donde la salida es anterior al ingreso (error)
        if (totalSegundos < 0) {
            return "00:00:00";
        }
        
        long horas = totalSegundos / 3600;
        long minutos = (totalSegundos % 3600) / 60;
        long segundos = totalSegundos % 60;
        
        return String.format("%02d:%02d:%02d", horas, minutos, segundos);
    }
 
    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm:ss");
        String horaIngresoStr = (horaIngreso != null) ? horaIngreso.format(f) : "N/A";
    
        return String.format(
            "\n┌─────────────────────────────────────────┐\n" +
            "│           REGISTRO CAMIÓN               │\n" +
            "├─────────────────────────────────────────┤\n" +
            "│ Placa:      %-27s │\n" +
            "│ Conductor:  %-27s │\n" +
            "│ Bultos:     %-27s │\n" +
            "│ Destino:    %-27s │\n" +
            "│ Ingreso:    %-27s │\n" +
            "└─────────────────────────────────────────┘",
            placa, conductor, bultosCargados, destino, horaIngresoStr
        );
}
}
