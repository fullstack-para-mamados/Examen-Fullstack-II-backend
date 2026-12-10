package cl.gotyshop;
//imports
import java.util.List;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/productos") @RequiredArgsConstructor
public class ProductoController {
    private final ProductoService service;
    @GetMapping public List<Producto> listar() { return service.listar(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@Valid @RequestBody Producto datos) { return service.crear(datos); }
    @PutMapping("/{id}") public Producto editar(@PathVariable long id,@Valid @RequestBody Producto datos) {
        return service.editar(id,datos);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable long id) { service.eliminar(id); }
}
