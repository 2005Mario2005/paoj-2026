package com.pao.laboratory09.exercise3;

import com.pao.laboratory09.exercise1.Tranzactie;

public class ProcessorThread implements Runnable {
    private final CoadaTranzactii coada;

    public volatile boolean activ = true;

    private int numarTranzactiiProcesate = 0;

    public ProcessorThread(CoadaTranzactii coada) {
        this.coada = coada;
    }

    @Override
    public void run() {
        try {
            while (activ || !coada.isGoala()) {

                if (!activ && coada.isGoala()) {
                    break;
                }

                Tranzactie t = null;

                synchronized (coada) {
                    if (!coada.isGoala() || activ) {
                        t = coada.extrage();
                    }
                }

                if (t != null) {
                    numarTranzactiiProcesate++;
                    System.out.println("[Processor] Factura #" + t.getId() + " - " + t.toString().split(":")[1].split("\\|")[0].trim() + " | " + t.getData());

                    // simulare timp de procesare a tranzactiei (consumatorul este putin mai incet decat un singur producator)
                    Thread.sleep(80);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("[Processor] a fost intrerupt.");
            Thread.currentThread().interrupt();
        }
    }

    public int getNumarTranzactiiProcesate() {
        return numarTranzactiiProcesate;
    }
}