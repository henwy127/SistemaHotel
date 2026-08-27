package model.Exercicio14;

import java.util.HashMap;
import java.util.Map;

public class Exercicio14 {
    public static void main(String[] args) {
        Map<Integer, String> quartosHospedes = new HashMap<>();

        quartosHospedes.put(101, "Ana");
        quartosHospedes.put(102, "Bruno");
        quartosHospedes.put(103, "Carlos");
        quartosHospedes.put(104, "Diana");
        quartosHospedes.put(105, "Eduardo");

        for (Map.Entry<Integer, String> entrada : quartosHospedes.entrySet()) {
            System.out.println("Quarto " + entrada.getKey() + " -> Hóspede: " + entrada.getValue());
        }
    }
}
