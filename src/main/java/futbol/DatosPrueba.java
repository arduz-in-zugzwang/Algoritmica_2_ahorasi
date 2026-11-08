package futbol;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;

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

        // 3. Uruguay 1 - 0 Brasil (Nulo: autor = null en autogol)
        Partido p3 = new Partido(503, uruguay, brasil, sampaio, LocalDateTime.of(2026, 6, 10, 19, 0),
                Arrays.asList(mele, valverde, nunez), Arrays.asList(alisson, vinicius, rodrygo),
                Collections.singletonList(new Gol(7, null, 30, true)),
                Arrays.asList(new Tarjeta(3, valverde, 22, TipoTarjeta.AMARILLA), new Tarjeta(4, vinicius, 88, TipoTarjeta.ROJA)), true);

        // 4. Uruguay 1 - 1 Argentina
        Partido p4 = new Partido(504, uruguay, argentina, sampaio, LocalDateTime.of(2026, 6, 15, 18, 0),
                Arrays.asList(mele, valverde, nunez), Arrays.asList(martinez, messi, alvarez),
                Arrays.asList(new Gol(8, alvarez, 15, false), new Gol(9, nunez, 50, false)),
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
    }
}
