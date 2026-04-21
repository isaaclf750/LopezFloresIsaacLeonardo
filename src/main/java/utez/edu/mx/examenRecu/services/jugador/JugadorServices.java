package utez.edu.mx.examenRecu.services.jugador;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import utez.edu.mx.examenRecu.models.jugador.BeanJugador;
import utez.edu.mx.examenRecu.models.jugador.JugadorRepository;

@Service
public class JugadorServices {

    private JugadorRepository jugadorRepository;

    public JugadorServices(JugadorRepository jugadorRepository){
        this.jugadorRepository = jugadorRepository;
    }

    @Transactional
    public BeanJugador recargarSaldo(Long jugadorId, double monto){

        Optional<BeanJugador> jugadorOpt = jugadorRepository.findById(jugadorId);

        if(jugadorOpt.isEmpty()){
            throw new RuntimeException("Jugador no existe");
        }

        BeanJugador jugador = jugadorOpt.get();
        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }
}