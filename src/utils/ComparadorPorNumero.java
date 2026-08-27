package utils;

import model.Quarto;

import java.util.Comparator;

public class ComparadorPorNumero implements Comparator<Quarto> {
    @Override
    public int compare(Quarto q1, Quarto q2) {
        return Integer.compare(q1.getNumero(), q2.getNumero());
    }
}
