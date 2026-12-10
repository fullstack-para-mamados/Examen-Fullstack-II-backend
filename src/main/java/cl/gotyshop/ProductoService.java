package cl.gotyshop;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Service @RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository repo;
    public List<Producto> listar() { return repo.findAll(); }
    private Producto buscar(long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    public Producto crear(Producto datos) { datos.setId(null); return repo.save(datos); }
    @Transactional
    public Producto editar(long id, Producto datos) {
        Producto actual = buscar(id);
        actual.setNombre(datos.getNombre()); actual.setPrecio(datos.getPrecio());
        actual.setCategoria(datos.getCategoria()); actual.setImagen(datos.getImagen());
        return actual;
    }
    @Transactional public void eliminar(long id) { repo.delete(buscar(id)); }
}
