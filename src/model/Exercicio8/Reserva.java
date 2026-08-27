package model.Exercicio8;

import model.Exercicio17.StatusReserva;

public class Reserva {
    private int codigo;
    private String hospede;
    private StatusReserva status;

    public Reserva(int codigo, String hospede, StatusReserva status) {
        this.codigo = codigo;
        this.hospede = hospede;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reserva: " +
                "Codigo: " + codigo +
                ", Hóspede: " + hospede +
                ", Status: " + status ;
    }
}