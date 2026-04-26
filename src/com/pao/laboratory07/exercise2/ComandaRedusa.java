package com.pao.laboratory07.exercise2;

public final class ComandaRedusa extends Comanda {
    private double pret;
    private int discountProcent;

    public ComandaRedusa(String nume, double pret, int discountProcent) {
        super(nume);
        this.pret = pret;
        this.discountProcent = discountProcent;
    }

    @Override
    public double pretFinal() {
        return this.pret * (1 - this.discountProcent / 100.0);
    }

    @Override
    public String descriere() {
        // Folosim %% pentru a afișa caracterul % în String.format
        return String.format("DISCOUNTED: %s, pret: %.2f lei (-%d%%) [%s]", this.nume, pretFinal(), this.discountProcent, this.stare);
    }
}