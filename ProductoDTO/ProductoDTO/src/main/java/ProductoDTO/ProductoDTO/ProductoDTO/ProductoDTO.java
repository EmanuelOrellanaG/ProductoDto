package ProductoDTO.ProductoDTO.ProductoDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class ProductoDTO {


    private Integer ID;
    @NotNull(message = "No puede estar nullo")
    @NotBlank(message = "No puede estar en blanco")
    private String nombre;
    @NotNull (message = "No puede estar nullo")
    @NotBlank(message = "No puede estar en blanco")
    private String descripcion;



}