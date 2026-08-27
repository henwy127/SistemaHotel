package model.Exercicio9;

import java.util.ArrayList;
import java.util.List;

public class Exercicio9 {
    public static void main(String[] args) {
        List<String> hospedes = new ArrayList<>();

        hospedes.add("Ana");
        hospedes.add("Bruno");
        hospedes.add("Carlos");
        hospedes.add("Diana");
        hospedes.add("Eduardo");

        for (int i = 0; i < hospedes.size(); i++) {
            System.out.println(hospedes.get(i));
        }
    }
}
