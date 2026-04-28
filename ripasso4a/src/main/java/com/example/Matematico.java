package com.example;

public class Matematico {
    private String nome;
    private String cognome;
    private int calcolo;

    @Override
    public String toString() {
        return "Matematico [nome=" + nome + ", cognome=" + cognome + ", calcolo=" + calcolo + "]";
    }

    public Matematico(String nome, String cognome, int calcolo) {
        this.nome = nome;
        this.cognome = cognome;
        this.calcolo = calcolo;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCognome() {
        return cognome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public int getCalcolo() {
        return calcolo;
    }
    public void setCalcolo(int calcolo) {
        this.calcolo = calcolo;
    }
    
}
