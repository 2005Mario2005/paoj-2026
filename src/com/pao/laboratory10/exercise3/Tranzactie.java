package com.pao.laboratory10.exercise3;

import java.util.Locale;

// clasa extinsa cu atribut suplimentar contSursa
public class Tranzactie {
    private int id;
    private double suma;
    private String data;
    private TipTranzactie tip;
    private String contSursa;

    // constructor pentru initializare campuri
    public Tranzactie(int id, double suma, String data, TipTranzactie tip, String contSursa) {
        this.id = id;
        this.suma = suma;
        this.data = data;
        this.tip = tip;
        this.contSursa = contSursa;
    }

    public int getId() {
        return id;
    }

    public double getSuma() {
        return suma;
    }

    public String getData() {
        return data;
    }

    public TipTranzactie getTip() {
        return tip;
    }

    public String getContSursa() {
        return contSursa;
    }

    // formatare string cu punct zecimal din standardul american
    @Override
    public String toString() {
        return String.format(Locale.US, "[%d] %s %s: %.2f RON (sursa: %s)", id, data, tip, suma, contSursa);
    }
}