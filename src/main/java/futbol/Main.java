package futbol;

/**
 * Main
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class Main {

    public static void main(String[] args) {
        // Verificación rápida en consola
        Torneo torneo = DatosPrueba.getTorneoPrueba();
        System.out.println("Torneo: " + torneo.getNombre());
        torneo.getPartidos().forEach(p -> {
            String arbitro = (p.getArbitroPrincipal() != null) ? p.getArbitroPrincipal().getApellido() : "POR CONFIRMAR";
            System.out.println("Partido: " + p.getEquipoLocal().getNombre() + " vs " + p.getEquipoVisitante().getNombre() + " | Árbitro: " + arbitro);
        });
        //tabla de posiciones
        //foreach para el resultado
        //nombre equipo | partidosjugados| partidosganados | goles a favor

        //tabla de goleadores
        //nombrejugador | cantidadgoles | nombreequipo
    }
}
