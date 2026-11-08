package futbol;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Jugador extends Persona {
    private Integer dorsal;       // Permite null
    private Posicion posicion;    // Permite null
    private PieHabil pieHabil;    // Permite null

    public Jugador(Integer id, String nombre, String apellido, LocalDate fechaNacimiento, 
                   String nacionalidad, Integer dorsal, Posicion posicion, PieHabil pieHabil) {
        super(id, nombre, apellido, fechaNacimiento, nacionalidad);
        this.dorsal = dorsal;
        this.posicion = posicion;
        this.pieHabil = pieHabil;
    }
}
