package utez.edu.mx.examenRecu.controller.partida.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PartidaDTO {

    @NotBlank(message = "El jugadorId es obligatorio")
    private Long jugadorId;

    @Min(value = 1, message = "La apuesta debe ser mayor a 0")
    private double apuesta;

    public Long getJugadorId() {
        return jugadorId;
    }

    public void setJugadorId(Long jugadorId) {
        this.jugadorId = jugadorId;
    }

    public double getApuesta() {
        return apuesta;
    }

    public void setApuesta(double apuesta) {
        this.apuesta = apuesta;
    }
}