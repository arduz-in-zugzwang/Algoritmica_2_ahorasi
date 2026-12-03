package futbol;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * DatosPrueba
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class DatosPrueba {

    public static Torneo getTorneoPrueba() {
        // --- Jugadores Argentina ---
        Jugador messi = new Jugador(1, "Lionel", "Messi", LocalDate.of(1987, 6, 24), "Argentina", 10, Posicion.DELANTERO, PieHabil.IZQUIERDO);
        Jugador martinez = new Jugador(2, "Emiliano", "Martínez", LocalDate.of(1992, 9, 2), "Argentina", 23, Posicion.PORTERO, PieHabil.DERECHO);
        // Nulos: fechaNacimiento = null, dorsal = null, pieHabil = null
        Jugador alvarez = new Jugador(3, "Julián", "Álvarez", null, "Argentina", null, Posicion.DELANTERO, null);

        // --- Jugadores Uruguay ---
        Jugador nunez = new Jugador(4, "Darwin", "Núñez", LocalDate.of(1999, 6, 24), "Uruguay", 9, Posicion.DELANTERO, PieHabil.DERECHO);
        Jugador valverde = new Jugador(5, "Federico", "Valverde", LocalDate.of(1998, 7, 22), "Uruguay", 15, Posicion.MEDIOCAMPISTA, PieHabil.DERECHO);
        // Nulos: dorsal = null, posicion = null
        Jugador mele = new Jugador(6, "Santiago", "Mele", LocalDate.of(1997, 9, 6), "Uruguay", null, null, PieHabil.DERECHO);

        // --- Jugadores Brasil ---
        Jugador vinicius = new Jugador(7, "Vinicius", "Júnior", LocalDate.of(2000, 7, 12), "Brasil", 7, Posicion.DELANTERO, PieHabil.DERECHO);
        Jugador rodrygo = new Jugador(8, "Rodrygo", "Goes", LocalDate.of(2001, 1, 9), "Brasil", 10, Posicion.DELANTERO, PieHabil.DERECHO);
        Jugador alisson = new Jugador(9, "Alisson", "Becker", LocalDate.of(1992, 10, 2), "Brasil", 1, Posicion.PORTERO, PieHabil.DERECHO);

        // --- Árbitros ---
        Arbitro roldan = new Arbitro(101, "Wilmar", "Roldán", LocalDate.of(1980, 1, 24), "Colombia", 20, "FIFA Internacional");
        // Nulos: fechaNacimiento = null, categoria = null
        Arbitro sampaio = new Arbitro(102, "Wilton", "Sampaio", null, "Brasil", 15, null);

        // --- Equipos ---
        Equipo argentina = new Equipo(201, "Argentina", "Buenos Aires", Arrays.asList(messi, martinez, alvarez));
        Equipo uruguay = new Equipo(202, "Uruguay", "Montevideo", Arrays.asList(nunez, valverde, mele));
        // Nulo: ciudad = null
        Equipo brasil = new Equipo(203, "Brasil", null, Arrays.asList(vinicius, rodrygo, alisson));

        // --- 9 PARTIDOS ---

        // 1. Argentina 2 - 1 Uruguay
        Partido p1 = new Partido(501, argentina, uruguay, roldan, LocalDateTime.of(2026, 6, 1, 18, 0),
                Arrays.asList(martinez, messi, alvarez), Arrays.asList(mele, valverde, nunez),
                Arrays.asList(new Gol(1, messi, 25, false), new Gol(2, nunez, 55, false), new Gol(3, alvarez, 80, false)),
                Collections.singletonList(new Tarjeta(1, valverde, 40, TipoTarjeta.AMARILLA)), true);

        // 2. Brasil 2 - 1 Argentina
        Partido p2 = new Partido(502, brasil, argentina, roldan, LocalDateTime.of(2026, 6, 5, 20, 0),
                Arrays.asList(alisson, vinicius, rodrygo), Arrays.asList(martinez, messi, alvarez),
                Arrays.asList(new Gol(4, vinicius, 12, false), new Gol(5, rodrygo, 44, false), new Gol(6, messi, 70, false)),
                Collections.singletonList(new Tarjeta(2, martinez, 65, TipoTarjeta.AMARILLA)), true);
/// ////////////////////////
        // 3. Uruguay 1 - 0 Brasil (Nulo: autor = null en autogol)
        Partido p3 = new Partido(503, uruguay, brasil, sampaio, LocalDateTime.of(2026, 6, 10, 19, 0),
                Arrays.asList(mele, valverde, nunez), Arrays.asList(alisson, vinicius, rodrygo),
                Collections.singletonList(new Gol(7, messi, 30, true)),
                Arrays.asList(new Tarjeta(3, valverde, 22, TipoTarjeta.AMARILLA), new Tarjeta(4, vinicius, 88, TipoTarjeta.ROJA)), true);
/// //////////////////////
        // 4. Uruguay 1 - 1 Argentina
        Partido p4 = new Partido(504, uruguay, argentina, sampaio, LocalDateTime.of(2026, 6, 15, 18, 0),
                Arrays.asList(mele, valverde, nunez), Arrays.asList(martinez, messi, alvarez),
                Arrays.asList(new Gol(8, alvarez, 15, true), new Gol(9, nunez, 50, false)),
                Collections.singletonList(new Tarjeta(5, nunez, 75, TipoTarjeta.AMARILLA)), true);

        // 5. Argentina 2 - 1 Brasil
        Partido p5 = new Partido(505, argentina, brasil, roldan, LocalDateTime.of(2026, 6, 20, 21, 0),
                Arrays.asList(martinez, messi, alvarez), Arrays.asList(alisson, vinicius, rodrygo),
                Arrays.asList(new Gol(10, messi, 10, false), new Gol(11, messi, 60, false), new Gol(12, rodrygo, 85, false)),
                Collections.singletonList(new Tarjeta(6, rodrygo, 33, TipoTarjeta.AMARILLA)), true);

        // 6. Brasil 2 - 1 Uruguay
        Partido p6 = new Partido(506, brasil, uruguay, roldan, LocalDateTime.of(2026, 6, 25, 19, 30),
                Arrays.asList(alisson, vinicius, rodrygo), Arrays.asList(mele, valverde, nunez),
                Arrays.asList(new Gol(13, vinicius, 5, false), new Gol(14, vinicius, 52, false), new Gol(15, valverde, 77, false)),
                Collections.singletonList(new Tarjeta(7, valverde, 80, TipoTarjeta.AMARILLA)), true);

        // 7. Argentina 1 - 0 Uruguay
        Partido p7 = new Partido(507, argentina, uruguay, sampaio, LocalDateTime.of(2026, 7, 1, 18, 0),
                Arrays.asList(martinez, messi, alvarez), Arrays.asList(mele, valverde, nunez),
                Collections.singletonList(new Gol(16, messi, 40, false)),
                Collections.singletonList(new Tarjeta(8, messi, 90, TipoTarjeta.AMARILLA)), true);

        // 8. Brasil 0 - 0 Argentina
        Partido p8 = new Partido(508, brasil, argentina, sampaio, LocalDateTime.of(2026, 7, 5, 20, 0),
                Arrays.asList(alisson, vinicius, rodrygo), Arrays.asList(martinez, messi, alvarez),
                Collections.emptyList(),
                Arrays.asList(new Tarjeta(9, alvarez, 18, TipoTarjeta.AMARILLA), new Tarjeta(10, rodrygo, 45, TipoTarjeta.AMARILLA)), true);

        // 9. Uruguay vs Brasil (Nulo: arbitroPrincipal = null, por jugar)
        Partido p9 = new Partido(509, uruguay, brasil, null, LocalDateTime.of(2026, 7, 10, 19, 0),
                Arrays.asList(mele, valverde, nunez), Arrays.asList(alisson, vinicius, rodrygo),
                Collections.emptyList(), Collections.emptyList(), false);

        // Torneo
        Torneo copaSudamericana = new Torneo(1, "Copa Triangular Sudamericana", 2026,
                Arrays.asList(argentina, uruguay, brasil),
                Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9));
        return copaSudamericana;

        //plantilla es lista de jugadores
        ///nombrejugador | cantidadgoles | nombreequipo
    }

    private static long golesDelEquipo(Partido p, Equipo equipo) {
        boolean esLocal = p.getEquipoLocal().equals(equipo);
        List<Jugador> miAlineacion = esLocal ? p.getAlineacionLocal() : p.getAlineacionVisitante();
        List<Jugador> alineacionRival = esLocal ? p.getAlineacionVisitante() : p.getAlineacionLocal();

        return p.getGoles().stream()
                .filter(g -> g.getAutor() != null) // descarta el autogol sin autor
                .filter(g -> Boolean.TRUE.equals(g.getEsAutogol())
                        ? alineacionRival.contains(g.getAutor())   // autogol del rival = a mi favor
                        : miAlineacion.contains(g.getAutor()))     // gol normal de los míos
                .count();
    }

    private static boolean haGanado(Partido p, Equipo equipo) {
        long golesLocal = golesDelEquipo(p, p.getEquipoLocal());
        long golesVisitante = golesDelEquipo(p, p.getEquipoVisitante());
        return p.getEquipoLocal().equals(equipo)
                ? golesLocal > golesVisitante
                : golesVisitante > golesLocal;
    }

//    System.out.println("Examen -----");
//    List<String> nombreGoleadores= torneo.getPartidos().stream()
//            .flatMap(x->x.getGoles().stream().filter(y-> y.getAutor()!=null)).map(x->x.getAutor().getNombre()).toList();
//        System.out.println(nombreGoleadores);
//
//    Map<String, Long>  agruparGoleadores=nombreGoleadores.stream()
//            .collect(Collectors.groupingBy(x->x,Collectors.counting()));
//
//        agruparGoleadores.entrySet()
//                .stream()
//                .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
//            .forEach(entrada ->{
//        String nombre= entrada.getKey();
//        Long goles= entrada.getValue();
//
//        String nombreEquipo= torneo.getEquipos().stream().filter(equipo -> equipo.getPlantilla().stream().anyMatch(jugador->jugador.getNombre().equalsIgnoreCase(nombre))).map(equipo -> equipo.getNombre()).findFirst().orElse("Nada");
//        System.out.println(nombre + " | " + goles+ " | "+ nombreEquipo );
//
//
//    }
//                );

    private static List<String> rachaUltimosTres(String nombreEquipo) {
        Torneo copaSudamericana = getTorneoPrueba();
        Equipo equipo= copaSudamericana.getEquipos().stream()
                .filter(e -> e.getNombre().equals(nombreEquipo)).findFirst().orElse(null);

        if (equipo==null) {
            return Collections.emptyList();
        }
        return copaSudamericana.getPartidos().stream()
                .filter(p -> p.getEquipoLocal().equals(equipo)
                        || p.getEquipoVisitante().equals(equipo))
                .filter(p->p.getJugado())
                .limit(3)
                .map(p -> {
                    long golesEquipo= p.getGoles().stream()
                            .filter(g -> g.getAutor() != null)
                            .filter(g -> {
                                return p.getEquipoLocal().equals(equipo) ?
                                        equipo.getPlantilla().stream()
                                        .anyMatch(j -> j.equals(g.getAutor())):
                                        equipo.getPlantilla().stream()
                                        .anyMatch(j -> j.equals(g.getAutor()));
                            }).count();
                    Equipo rival= p.getEquipoLocal().equals(equipo) ?
                            p.getEquipoVisitante():p.getEquipoLocal();
                    long golesRival= p.getGoles().stream()
                            .filter(g -> g.getAutor() != null )
                            .filter(g -> rival.getPlantilla().stream()
                                    .anyMatch(j -> j.equals(g.getAutor()))).count();

                    if (golesEquipo > golesRival){
                        return "V";
                    } else if (golesEquipo == golesRival) {
                        return "E";
                    }else {
                        return "D";
                    }
                }).toList();
    }


    static void main() {

        Torneo copaSudamericana = getTorneoPrueba();

        copaSudamericana.getEquipos().stream()
                .map(Equipo::getNombre)
                .forEach(l -> {
                    System.out.println(l + " "+rachaUltimosTres(l));;
                });
//
////        Stream<Gol> todoslosgoles= copaSudamericana.getPartidos().stream()
////                .flatMap(i -> i.getGoles().stream());
////
////        Stream<Jugador> jugadorescongoles= copaSudamericana.getPartidos().stream()
////                .flatMap(i -> i.getGoles().stream())
////                .map(o -> o.getAutor());
//
//        Map<String, Long> jugadorygoles = copaSudamericana.getPartidos().stream()
//                .flatMap(o -> o.getGoles().stream())
//                .filter(e -> e.getAutor() != null)
//                .map(u -> u.getAutor())
//                .collect(Collectors.groupingBy(
//                        i -> i.getNombre(),
//                        Collectors.counting()
//                ));
//
//        Map<String, String> jugadoryequipo = copaSudamericana.getEquipos().stream()
//                .flatMap(o -> o.getPlantilla().stream())
//                .collect(Collectors.toMap(e -> e.getNombre()
//                                , o -> o.getNacionalidad()));
//
////        System.out.println(jugadoryequipo);
//        List<String> resultado = jugadoryequipo.entrySet().stream()
//                .map(entry -> {
//                    String nombre = entry.getKey();
//                    String equipo = entry.getValue();
//                    long goles = jugadorygoles.getOrDefault(nombre, 0L);
//                    return nombre + " | " + goles + " | " + equipo;
//                })
//                .collect(Collectors.toList());
//
////        resultado.forEach(System.out::println);
//        //nombre equipo | partidosjugados| partidosganados | goles a favor
//        copaSudamericana.getEquipos().stream()
//                .map(equipo -> {
//                    List<Partido> jugados = copaSudamericana.getPartidos().stream()
//                            .filter(p -> Boolean.TRUE.equals(p.getJugado()))
//                            .filter(p -> p.getEquipoLocal().equals(equipo) || p.getEquipoVisitante().equals(equipo))
//                            .collect(Collectors.toList());
//
//                    long partidosJugados = jugados.size();
//                    long partidosGanados = jugados.stream().filter(p -> haGanado(p, equipo)).count();
//                    long golesAFavor = jugados.stream().mapToLong(p -> golesDelEquipo(p, equipo)).sum();
//
//                    return equipo.getNombre() + " | " + partidosJugados + " | " + partidosGanados + " | " + golesAFavor;
//                })
//                .forEach(System.out::println);
//
//        System.out.println("Practicar --------------------------------");
//
//        //nombre completo | equipo | goles anotados | tarjetas amarillas | ¿expulsado?
//        copaSudamericana.getEquipos().stream()
//                .flatMap(e -> e.getPlantilla().stream())
//                .forEach(jugador -> {
//                    String nombreCompleto = jugador.getNombre() + " " + jugador.getApellido();
//                    String equipo = copaSudamericana.getEquipos().stream()
//                            .filter(e -> e.getPlantilla().contains(jugador))
//                            .map(e -> e.getNombre()) .findFirst() .orElse("Error");
//                    long golesAnotados = jugadorygoles.getOrDefault(nombreCompleto, 0L);
//                    long tarjetasAmarillas = copaSudamericana.getPartidos().stream()
//                            .flatMap(p -> p.getTarjetas().stream())
//                            .filter(t -> t.getSancionado().equals(jugador))
//                            .filter(t -> t.getTipo() == TipoTarjeta.AMARILLA).count();
//                    boolean expulsado = copaSudamericana.getPartidos().stream()
//                            .flatMap(p -> p.getTarjetas().stream())
//                            .anyMatch(t -> t.getSancionado().equals(jugador) && t.getTipo() == TipoTarjeta.ROJA);
//                    System.out.println( nombreCompleto + " | " + equipo + " | " + golesAnotados + " | " + tarjetasAmarillas + " | " + expulsado );
//                });
        //2. [V,E,D] [V,V,V]

        //nombre equi, obtener una lista de la racha, arreglo de caracteres
        //3. tabla de equipos y autogoles (cantidad)

//        Map<String, Long> tablaautogoles= copaSudamericana.getEquipos().stream()
//                .collect(Collectors.groupingBy(equi -> equi.getNombre(), ))
////                .forEach(equi -> {
////                    String nombreequipo = equi.getNombre();
////                    long autogoles= copaSudamericana.getPartidos()
////                            .stream().flatMap(eso -> eso.getGoles().stream())
////                            .anyMatch(o -> o.getEsAutogol() == true);
////                });

    }
}
