package model.Exercicio25;

import model.Quarto;
import model.Tipo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Exercicio25 {
    public static void main(String[] args) {
        List<Quarto> quartos = new ArrayList<>();

        quartos.add(new Quarto(105, Tipo.SUITE));
        quartos.add(new Quarto(101, Tipo.SIMPLES));
        quartos.add(new Quarto(103, Tipo.DUPLO));

        Collections.sort(quartos, (q1, q2) -> Integer.compare(q1.getNumero(), q2.getNumero()));

        for (Quarto quarto : quartos) {
            System.out.println(quarto);
        }
    }
}
