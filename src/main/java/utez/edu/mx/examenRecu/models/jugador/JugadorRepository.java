package utez.edu.mx.examenRecu.models.jugador;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepository extends JpaRepository <BeanJugador, Long> {
    BeanJugador findByNombre(String nombre);
}
