package utez.edu.mx.examenRecu.models.tiro;

import jakarta.persistence.*;
import utez.edu.mx.examenRecu.models.partida.BeanPartida;

@Entity
public class BeanTiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "partida_id")
    private BeanPartida partida;
    private int valorDado1;
    private int valorDado2;
    private int suma;
    private boolean esGanador;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BeanPartida getPartida() {
        return partida;
    }

    public void setPartida(BeanPartida partida) {
        this.partida = partida;
    }

    public int getValorDado1() {
        return valorDado1;
    }

    public void setValorDado1(int valorDado1) {
        this.valorDado1 = valorDado1;
    }

    public int getValorDado2() {
        return valorDado2;
    }

    public void setValorDado2(int valorDado2) {
        this.valorDado2 = valorDado2;
    }

    public int getSuma() {
        return suma;
    }

    public void setSuma(int suma) {
        this.suma = suma;
    }

    public boolean isEsGanador() {
        return esGanador;
    }

    public void setEsGanador(boolean esGanador) {
        this.esGanador = esGanador;
    }
}
