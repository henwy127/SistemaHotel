package model.Exercicio18;

import model.Exercicio17.StatusReserva;
import model.Exercicio8.Reserva;

public class Exercicio18 {
    public static void main(String[] args) {
        Reserva reserva = new Reserva(1, "Ana", StatusReserva.CONFIRMADA);
        System.out.println(reserva);
    }
}
