package model;

import java.util.ArrayList;
import java.util.List;

public class Hospede {
    private String nome;
    private String CPF;
    List<String> hospedes;

    public Hospede(String nome, String CPF) {
        this.nome = nome;
        this.CPF = CPF;
    }

//Conceito: Sobrecarga de construtores,
// como forma de fornecer mais de uma forma de inicializar um objeto

    public Hospede(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }
}
