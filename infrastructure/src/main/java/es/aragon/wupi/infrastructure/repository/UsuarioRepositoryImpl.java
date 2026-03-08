package es.aragon.wupi.infrastructure.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import es.aragon.wupi.domain.model.Usuario;
import es.aragon.wupi.domain.repository.IUsuarioRepository;
import es.aragon.wupi.infrastructure.entity.UsuarioEntity;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class UsuarioRepositoryImpl implements IUsuarioRepository {
    
    @Autowired 
    private JpaUsuarioRepository jpaRepo;

    @Override
    public Usuario guardar(Usuario u) {
        UsuarioEntity entity = new UsuarioEntity();
        // Mapeo manual (Domain -> Entity)
        entity.nombre = u.nombre;
        entity.apellidos = u.apellidos;
        entity.dni = u.dni;
        jpaRepo.save(entity);
        return u;
    }

    @Override
    public List<Usuario> listar() {
        return jpaRepo.findAll()
                .stream()
                .map(this::toUsuario)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        jpaRepo.deleteById(id);
    }

    private Usuario toUsuario(UsuarioEntity entity) {
        Usuario u = new Usuario();
        u.nombre = entity.nombre;
        u.apellidos = entity.apellidos;
        u.dni = entity.dni;
        return u;
    }
}