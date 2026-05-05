import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
/**
 * Servicio de dominio: orquesta el ingreso, despacho y consulta de camiones.
 * NO imprime en consola. Devuelve datos o lanza excepciones; la capa UI los formatea.
 */
public class PatioCargue {
 
    public static final int CAPACIDAD_MAXIMA = 8;
    private final Pila<Camion> patio;
    private final List<Camion> historialDespachos;
 
    public PatioCargue() {
        this.patio = new Pila<>(CAPACIDAD_MAXIMA);
        this.historialDespachos = new ArrayList<>();
    }
 
    public void registrarIngreso(Camion c) {
        if (c == null) throw new IllegalArgumentException("Camión nulo.");
        if (patio.estaLlena()) {
            throw new IllegalStateException(
                "Patio lleno: el camión " + c.getPlaca() + " debe esperar fuera del patio.");
        }
        if (placaYaEnPatio(c.getPlaca())) {
            throw new IllegalStateException(
                "La placa " + c.getPlaca() + " ya se encuentra en el patio.");
        }
        patio.push(c);
    }
 
    public Camion despachar() {
        if (patio.isEmpty()) {
            throw new IllegalStateException("No hay camiones para despachar.");
        }
        Camion c = patio.pop();
        c.marcarSalida();
        historialDespachos.add(c);
        return c;
    }
 
    public Camion consultarSiguiente() {
        if (patio.isEmpty()) {
            throw new IllegalStateException("No hay camiones en el patio.");
        }
        return patio.peek();
    }
 
    /** Devuelve los camiones del patio desde el tope hasta el fondo, sin modificar la pila. */
    public Camion[] listarPatio() {
        Object[] copia = patio.aArregloDesdeTope();
        Camion[] resultado = new Camion[copia.length];
        for (int i = 0; i < copia.length; i++) {
            resultado[i] = (Camion) copia[i];
        }
        return resultado;
    }
 
    public int ocupacion()      { return patio.size(); }
    public int espaciosLibres() { return CAPACIDAD_MAXIMA - patio.size(); }
 
    public List<Camion> historialDespachos() {
        return new ArrayList<>(historialDespachos);   // copia defensiva
    }
 
    public Map<String, Integer> bultosPorDestino() {
        Map<String, Integer> resumen = new HashMap<>();
        for (Camion c : historialDespachos) {
            resumen.merge(c.getDestino(), c.getBultos(), Integer::sum);
        }
        return resumen;
    }
 
    private boolean placaYaEnPatio(String placa) {
        for (Object o : patio.aArregloDesdeTope()) {
            if (((Camion) o).getPlaca().equalsIgnoreCase(placa)) return true;
        }
        return false;
    }
}
