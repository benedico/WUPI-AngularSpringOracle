package es.aragon.wupi.infrastructure.repository;
import es.aragon.wupi.domain.repository.IMensajeRepository;
import org.springframework.stereotype.Repository;

@Repository
public class OracleMensajeRepository implements IMensajeRepository {
    @Override
    public String obtenerMensajeDeBD() {
        // Aquí iría tu consulta real a Oracle 12c
        return "Hola desde Oracle 12c (vía Hexagonal Architecture)";
    }
}
