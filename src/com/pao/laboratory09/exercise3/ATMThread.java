package com.pao.laboratory09.exercise3;

import com.pao.laboratory09.exercise1.TipTranzactie;
import com.pao.laboratory09.exercise1.Tranzactie;

public class ATMThread extends Thread {
    private final int idAtm;
    private final CoadaTranzactii coada;
    private final int NUMAR_TRANZACTII = 4;

    public ATMThread(int idAtm, CoadaTranzactii coada) {
        this.idAtm = idAtm;
        this.coada = coada;
        this.setName("ATM-" + idAtm);
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= NUMAR_TRANZACTII; i++) {
                int idTranzactie = idAtm * 100 + i;
                double suma = 100.0 * i;

                Tranzactie t = new Tranzactie(
                        idTranzactie,
                        suma,
                        "2024-05-01",
                        "RO0" + idAtm + "SRC",
                        "RO0" + idAtm + "DST",
                        TipTranzactie.CREDIT
                );

                System.out.println("[" + this.getName() + "] trimite: Tranzactie #" + idTranzactie + " " + suma + " RON");

                coada.adauga(t);

                Thread.sleep(50);
            }
        } catch (InterruptedException e) {
            System.out.println("[" + this.getName() + "] a fost intrerupt.");
            Thread.currentThread().interrupt();
        }
    }
}