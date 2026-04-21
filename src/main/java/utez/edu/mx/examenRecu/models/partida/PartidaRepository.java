package utez.edu.mx.examenRecu.models.partida;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<BeanPartida, Long> {

 List<BeanPartida> findByJugadorId(Long jugadorId);

}