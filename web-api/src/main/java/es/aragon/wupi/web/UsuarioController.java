package es.aragon.wupi.web;

// Imports de Spring
import org.springframework.web.bind.annotation.*;

// Imports de Java
import java.util.List;

// Imports de tus otros módulos (Domain)
import es.aragon.wupi.domain.model.Usuario;
import es.aragon.wupi.domain.repository.IUsuarioRepository;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final IUsuarioRepository repo;

    public UsuarioController(IUsuarioRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public void crear(@RequestBody Usuario u) {
        repo.guardar(u);
    }

    @GetMapping
    public List<Usuario> listar() {
        return repo.listar();
    }
}
