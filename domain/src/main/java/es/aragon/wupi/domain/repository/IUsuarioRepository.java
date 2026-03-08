package es.aragon.wupi.domain.repository;
import es.aragon.wupi.domain.model.Usuario;
import java.util.List;

public interface IUsuarioRepository {
    Usuario guardar(Usuario u);
    List<Usuario> listar();
    void eliminar(Long id);
}