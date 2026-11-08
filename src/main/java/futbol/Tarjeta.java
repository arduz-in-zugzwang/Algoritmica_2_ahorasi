package futbol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarjeta {
    private Integer id;
    private Jugador sancionado;
    private Integer minuto;
    private TipoTarjeta tipo;
}
