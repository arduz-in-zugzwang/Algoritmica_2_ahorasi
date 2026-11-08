package futbol;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Equipo {
    private Integer id;
    private String nombre;
    private String ciudad;        // Permite null
    private List<Jugador> plantilla;
}
