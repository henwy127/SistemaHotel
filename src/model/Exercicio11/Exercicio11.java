package model.Exercicio11;

import model.Quarto;

import java.util.ArrayList;
import java.util.List;

public class Exercicio11 {
    public static void main(String[] args) {
        List<Quarto> quartos = new ArrayList<>();

        Quarto q1 = new Quarto(101);
        Quarto q2 = new Quarto(102);
        Quarto q3 = new Quarto(103);

        quartos.add(q1);
        quartos.add(q2);
        quartos.add(q3);

        System.out.println("Antes " +
                "");
        for (Quarto quarto : quartos) {
            System.out.println(quarto);
        }
        quartos.remove(q3);

        System.out.println("Depois" +
                "");
        for (Quarto quarto : quartos) {
            System.out.println(quarto);
        }
    }
}
