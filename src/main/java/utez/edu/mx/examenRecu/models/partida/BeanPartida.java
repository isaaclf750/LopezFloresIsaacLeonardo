package utez.edu.mx.examenRecu.models.partida;

import jakarta.persistence.*;
import utez.edu.mx.examenRecu.models.jugador.BeanJugador;

import java.time.LocalDateTime;

@Entity
public class BeanPartida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private ENUM_PARTIDA estado;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private BeanJugador jugador;

    private double apuesta;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public ENUM_PARTIDA getEstado() {
        return estado;
    }

    public void setEstado(ENUM_PARTIDA estado) {
        this.estado = estado;
    }

    public BeanJugador getJugador() {
        return jugador;
    }

    public void setJugador(BeanJugador jugador) {
        this.jugador = jugador;
    }

    public double getApuesta() {
        return apuesta;
    }

    public void setApuesta(double apuesta) {
        this.apuesta = apuesta;
    }
}
