import java.util.Map;
import java.util.Scanner;
import java.util.List;
 
public class MenuPrincipal {
    
    /*Variable global de sanner */
    private static final Scanner sc = new Scanner(System.in);
    /*variable globlal del patio de cargue */
    private static final PatioCargue patio = new PatioCargue();

    /*=============mostrar menu ===============================*/

    private static void mostrarMenu() {

        System.out.println(
            "\n┌─────────────────────────┐\n" +
            "│       MENÚ PRINCIPAL    │\n" +
            "├─────────────────────────┤\n" +
            "│ 1. Registrar ingreso    │\n" +
            "│ 2. Despachar siguiente  │\n" +
            "│ 3. Consultar siguiente  │\n" +
            "│ 4. Listar patio         │\n" +
            "│ 5. Ocupación actual     │\n" +
            "│ 6. Reporte de despachos │\n" +
            "│ 7. Salir                │\n" +
            "└─────────────────────────┘"
        );
    }
    /* ============== END mostrar menu =========================*/
    /* ==============metodos menu================================= */
    
    /*Captura de datos por teclado para el menu principal (1. Registrar ingreso) */
    private static void opcionIngreso() {
        //System.out.print("  Placa (AAA999): ");  
        //String placa = SC.nextLine().trim().toUpperCase();
        String placa = leerString("  Placa (AAA999): ");
        //System.out.print("  Conductor: ");        
        //String cond  = SC.nextLine().trim();
        String cond  = leerString("  Conductor: "); 
        int bultos = leerEntero("  Bultos (1-700): ");
        //System.out.print("  Destino: ");          
        //String dest  = SC.nextLine().trim();
        String dest  = leerString("  Destino: "); 
        Camion objetoCamion = new Camion(placa, cond, bultos, dest);
        patio.registrarIngreso(objetoCamion);
        System.out.println("  ✓ Ingresado: " + objetoCamion);
    }
 
    private static void opcionDespachar() {
        Camion objetoCamion = patio.despachar();
        System.out.println("  ✓ Despachado: " + objetoCamion.getPlaca() +
                " | tiempo en patio: " + objetoCamion.tiempoEnPatio());
    }
 
    private static void opcionConsultar() {
        Camion objetoCamion = patio.consultarSiguiente();
        System.out.println("  → Siguiente en salir: " + objetoCamion);
    }
 
    private static void opcionListar() {
        Camion[] cs = patio.listarPatio();
        if (cs.length == 0) { 
            System.out.println("  (patio vacío)"); 
            return; 
        }
        System.out.println("  Patio (tope → fondo):");
        for (int i = 0; i < cs.length; i++) {
            String marca = (i == 0) ? " ← TOPE" : "";
            System.out.println("   " + (i + 1) + ". " + cs[i] + marca);
        }
    }
 
    private static void opcionOcupacion() {
        System.out.printf("  Ocupación: %d/%d  |  Espacios libres: %d%n",
                patio.ocupacion(), PatioCargue.CAPACIDAD_MAXIMA, patio.espaciosLibres());
    }
 
    private static void opcionReporte() {
        List<Camion> historial = patio.historialDespachos();
        if (historial.isEmpty()) { System.out.println("  (sin despachos aún)"); return; }
        System.out.println("  Despachos de la jornada:");
        for (Camion objetoCamion : historial) {
            System.out.println("   • " + objetoCamion + "  (tiempo en patio: " + objetoCamion.tiempoEnPatio() + ")");
        }
        System.out.println("  ─ Totales por destino ─");
        for (Map.Entry<String, Integer> e : patio.bultosPorDestino().entrySet()) {
            System.out.printf("   %-15s %d bultos%n", e.getKey() + ":", e.getValue());
        }
    }
 
    private static void cerrar() {
        System.out.println("\nQuedan en el patio: " + patio.ocupacion() + " camión(es).");
        System.out.println("=== Sesión finalizada. Gracias. ===");
    }

    /*===================== END metodos menu */
 
    /*================== leer datos por teclado validaciones ================================== */
    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { 
                return Integer.parseInt(sc.nextLine().trim()); 
            }
            catch (NumberFormatException e) {
                System.out.println("  ✗ Ingrese un entero válido.");
            }
        }
    }

    private static String leerString(String prompt) {  
        while (true) {
            System.out.print(prompt);
            String inputString = sc.nextLine();
            switch (prompt) {
                case "  Placa (AAA999): ":
                    {
                        if (inputString == null || inputString.trim().isEmpty()) {
                            System.out.println("  ✗ La placa no puede estar vacía.");
                            continue;
                        }
                        inputString = inputString.trim().toUpperCase();
                        if (inputString.matches("[A-Z]{3}[0-9]{3}")) {
                            return inputString;
                        }
                        System.out.println("  ✗ Placa inválida. Formato: AAA999 (3 letras y 3 números)");
                        
                        break;
                    }
                case "  Conductor: ":
                    {
                        if (inputString == null || inputString.trim().isEmpty()) {
                            System.out.println("  ✗ Nombre del conductor no puede estar vacía.");
                            continue;
                        }
                        return inputString.trim();
                    } 
                    case "  Destino: ":
                        {
                            if (inputString == null || inputString.trim().isEmpty()) {
                                System.out.println("  ✗ El destino no puede estar vacío.");
                                continue;
                            }
                            return inputString.trim();
                        }
                default:
                    break;
            }
            
        }
    }
 
    public static void main(String[] args) {
        System.out.println("=== COOPARROZ Casanare — Sistema de despachos ===");
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int op = leerEntero("Opción: ");
            try {
                switch (op) {
                    case 1: 
                        opcionIngreso();
                        break;
                    case 2: 
                        opcionDespachar();
                        break;
                    case 3: 
                        opcionConsultar();
                        break;
                    case 4: 
                        opcionListar();
                        break;
                    case 5: 
                        opcionOcupacion();
                        break;
                    case 6: 
                        opcionReporte();
                        break;
                    case 7: 
                        continuar = false; 
                        cerrar();
                        break;
                    default: System.out.println("  ✗ Opción no válida.");
                }
            } catch (RuntimeException ex) {
                System.out.println("  ✗ " + ex.getMessage());
            }
        }
    }
}
