package utez.edu.mx.examenRecu.controller.partida;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import utez.edu.mx.examenRecu.controller.partida.dto.PartidaDTO;
import utez.edu.mx.examenRecu.models.partida.BeanPartida;
import utez.edu.mx.examenRecu.services.partida.PartidaServices;

@RestController
@RequestMapping("/api/partida")
@CrossOrigin({"*"})
public class PartidaController {

    private PartidaServices partidaService;

    public PartidaController(PartidaServices partidaService){
        this.partidaService = partidaService;
    }

    // 🎮 iniciar partida
    @PostMapping
    public ResponseEntity<BeanPartida> iniciarPartida(
            @Valid @RequestBody PartidaDTO payload
    ){
        return new ResponseEntity<>(
                partidaService.iniciarPartida(
                        payload.getJugadorId(),
                        payload.getApuesta()
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> finalizarPartida(
            @PathVariable Long id
    ){
        partidaService.finalizarPartidaManual(id);
        return new ResponseEntity<>("Partida finalizada", HttpStatus.OK);
    }

    @GetMapping("/historial/{jugadorId}")
    public ResponseEntity<List<BeanPartida>> obtenerHistorial(
            @PathVariable Long jugadorId
    ){
        return new ResponseEntity<>(
                partidaService.obtenerHistorial(jugadorId),
                HttpStatus.OK
        );
    }
}