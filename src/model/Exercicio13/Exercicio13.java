package model.Exercicio13;

import java.util.HashSet;
import java.util.Set;

public class Exercicio13 {
    public static void main(String[] args) {
        Set<String> servicos = new HashSet<>();

        servicos.add("Wi-Fi");
        servicos.add("Piscina");
        servicos.add("Academia");
        servicos.add("Wi-Fi");

        for (String servico : servicos) {
            System.out.println(servico);
        }
    }
}
//Explicação: Set não permite elementos duplicados,
// dessa forma quando "Wi-fi" aparece duplicado
// ele aparece somente uma vez