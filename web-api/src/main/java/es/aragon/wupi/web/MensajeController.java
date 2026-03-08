package es.aragon.wupi.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import es.aragon.wupi.domain.model.Mensaje;
import es.aragon.wupi.domain.repository.IMensajeRepository;

@RestController
public class MensajeController {
    private final IMensajeRepository repo; // Inyectamos la INTERFAZ, no la implementación

    public MensajeController(IMensajeRepository repo) { this.repo = repo; }

    @GetMapping("/api/hola")
    public Mensaje getHola() {
        return new Mensaje(repo.obtenerMensajeDeBD());
    }
}
