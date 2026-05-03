package com.pao.laboratory09.exercise3;

public class Main {
    public static void main(String[] args) {
        CoadaTranzactii coada = new CoadaTranzactii();

        ProcessorThread processor = new ProcessorThread(coada);
        Thread processorThread = new Thread(processor, "ProcessorThread");

        ATMThread atm1 = new ATMThread(1, coada);
        ATMThread atm2 = new ATMThread(2, coada);
        ATMThread atm3 = new ATMThread(3, coada);

        processorThread.start();

        atm1.start();
        atm2.start();
        atm3.start();

        try {
            atm1.join();
            atm2.join();
            atm3.join();

            processor.activ = false;

            synchronized (coada) {
                coada.notifyAll();
            }

            processorThread.join();

        } catch (InterruptedException e) {
            System.err.println("Thread-ul principal a fost intrerupt.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Toate tranzactiile procesate. Total: " + processor.getNumarTranzactiiProcesate());
    }
}