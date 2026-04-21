package utez.edu.mx.examenRecu.controller.tiro;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import utez.edu.mx.examenRecu.models.tiro.BeanTiro;
import utez.edu.mx.examenRecu.services.partida.PartidaServices;

@RestController
@RequestMapping("/api/tiro")
@CrossOrigin({"*"})
public class TiroController {

    private PartidaServices partidaService;

    public TiroController(PartidaServices partidaService){
        this.partidaService = partidaService;
    }

    @PostMapping("/{partidaId}")
    public ResponseEntity<BeanTiro> realizarTiro(
            @PathVariable Long partidaId
    ){
        return new ResponseEntity<>(
                partidaService.realizarTiro(partidaId),
                HttpStatus.OK
        );
    }
}