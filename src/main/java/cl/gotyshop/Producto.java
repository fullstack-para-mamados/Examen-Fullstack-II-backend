package cl.gotyshop;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor
    //Comando general
public class Producto {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(max=100) private String nombre;
    @NotNull @Min(1) private Integer precio;
    @NotBlank @Size(max=80) private String categoria;
    @NotBlank @Pattern(regexp="/img/[a-zA-Z0-9._-]+") private String imagen;
}
