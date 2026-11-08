package futbol;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Partido {
    private Integer id;
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private Arbitro arbitroPrincipal; // Permite null (partidos no asignados)
    private LocalDateTime fecha;
    private List<Jugador> alineacionLocal;
    private List<Jugador> alineacionVisitante;
    private List<Gol> goles;
    private List<Tarjeta> tarjetas;
    private Boolean jugado;
}
