package utez.edu.mx.examenRecu.controller.jugador;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import utez.edu.mx.examenRecu.models.jugador.BeanJugador;
import utez.edu.mx.examenRecu.services.jugador.JugadorServices;

@RestController
@RequestMapping("/api/jugador")
@CrossOrigin({"*"})
public class JugadorController {

    private JugadorServices jugadorService;

    public JugadorController(JugadorServices jugadorService){
        this.jugadorService = jugadorService;
    }

    @PutMapping("/recargar")
    public ResponseEntity<BeanJugador> recargarSaldo(
            @RequestParam Long jugadorId,
            @RequestParam double monto
    ){
        return new ResponseEntity<>(
                jugadorService.recargarSaldo(jugadorId, monto),
                HttpStatus.OK
        );
    }
}