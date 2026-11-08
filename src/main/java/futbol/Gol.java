package futbol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Gol {
    private Integer id;
    private Jugador autor;       // Permite null (para autogoles)
    private Integer minuto;
    private Boolean esAutogol;
}
