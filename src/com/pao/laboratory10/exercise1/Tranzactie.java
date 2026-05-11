package com.pao.laboratory10.exercise1;

import java.util.Locale;

// clasa model pentru o tranzactie
public class Tranzactie {
    private int id;
    private double suma;
    private String data;
    private TipTranzactie tip;

    // constructor pentru initializare campuri
    public Tranzactie(int id, double suma, String data, TipTranzactie tip) {
        this.id = id;
        this.suma = suma;
        this.data = data;
        this.tip = tip;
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

    // US locale pentru punct zecimal
    @Override
    public String toString() {
        return String.format(Locale.US, "[%d] %s %s: %.2f RON", id, data, tip, suma);
    }
}