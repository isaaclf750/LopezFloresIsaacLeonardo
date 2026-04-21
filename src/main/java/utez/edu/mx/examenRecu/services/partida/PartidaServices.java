package utez.edu.mx.examenRecu.services.partida;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import utez.edu.mx.examenRecu.models.jugador.BeanJugador;
import utez.edu.mx.examenRecu.models.jugador.JugadorRepository;
import utez.edu.mx.examenRecu.models.partida.BeanPartida;
import utez.edu.mx.examenRecu.models.partida.PartidaRepository;
import utez.edu.mx.examenRecu.models.partida.ENUM_PARTIDA;
import utez.edu.mx.examenRecu.models.tiro.BeanTiro;
import utez.edu.mx.examenRecu.models.tiro.TiroRepository;

@Service
public class PartidaServices {

    private PartidaRepository partidaRepository;
    private JugadorRepository jugadorRepository;
    private TiroRepository tiroRepository;

    public PartidaServices(
            PartidaRepository partidaRepository,
            JugadorRepository jugadorRepository,
            TiroRepository tiroRepository
    ){
        this.partidaRepository = partidaRepository;
        this.jugadorRepository = jugadorRepository;
        this.tiroRepository = tiroRepository;
    }

    @Transactional(rollbackFor = Exception.class)
    public BeanPartida iniciarPartida(Long jugadorId, double apuesta){

        Optional<BeanJugador> jugadorOpt = jugadorRepository.findById(jugadorId);

        if(jugadorOpt.isEmpty()){
            throw new RuntimeException("Jugador no existe");
        }

        BeanJugador jugador = jugadorOpt.get();

        if(!jugador.isActivo()){
            throw new RuntimeException("Jugador inactivo");
        }

        if(jugador.getSaldo() < apuesta){
            throw new RuntimeException("Saldo insuficiente");
        }

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        BeanPartida partida = new BeanPartida();
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);
        partida.setEstado(ENUM_PARTIDA.EN_JUEGO);
        partida.setFecha(LocalDateTime.now());

        return partidaRepository.save(partida);
    }

    @Transactional(rollbackFor = Exception.class)
    public BeanTiro realizarTiro(Long partidaId){

        Optional<BeanPartida> partidaOpt = partidaRepository.findById(partidaId);

        if(partidaOpt.isEmpty()){
            throw new RuntimeException("Partida no existe");
        }

        BeanPartida partida = partidaOpt.get();

        if(partida.getEstado() == ENUM_PARTIDA.FINALIZADA){
            throw new RuntimeException("La partida ya terminó");
        }

        Random random = new Random();
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        BeanTiro tiro = new BeanTiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        BeanJugador jugador = partida.getJugador();

        if(suma == 7 || suma == 11){
            tiro.setEsGanador(true);
            partida.setEstado(ENUM_PARTIDA.FINALIZADA);

            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);

        } else if (suma == 2 || suma == 3 || suma == 12){
            tiro.setEsGanador(false);
            partida.setEstado(ENUM_PARTIDA.FINALIZADA);
        } else {
            tiro.setEsGanador(false);
        }
        partidaRepository.save(partida);
        return tiroRepository.save(tiro);
    }

    @Transactional
    public void finalizarPartidaManual(Long partidaId){

        Optional<BeanPartida> partidaOpt = partidaRepository.findById(partidaId);
        if(partidaOpt.isEmpty()){
            throw new RuntimeException("Partida no existe");
        }
        BeanPartida partida = partidaOpt.get();
        partida.setEstado(ENUM_PARTIDA.FINALIZADA);
        partidaRepository.save(partida);

    }
    @Transactional(readOnly = true)
    public List<BeanPartida> obtenerHistorial(Long jugadorId){
        return partidaRepository.findByJugadorId(jugadorId);
    }
}