package futbol;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Torneo {
    private Integer id;
    private String nombre;
    private Integer anio;
    private List<Equipo> equipos;
    private List<Partido> partidos;
}
