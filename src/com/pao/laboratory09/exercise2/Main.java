package com.pao.laboratory09.exercise2;

import com.pao.laboratory09.exercise1.TipTranzactie;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex2.bin";
    private static final int RECORD_SIZE = 32;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();

        // existenta directorului output
        File file = new File(OUTPUT_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        // citirea si scrierea initiala in format binar
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            for (int i = 0; i < n; i++) {
                int id = scanner.nextInt();
                double suma = scanner.nextDouble();
                String data = scanner.next();
                TipTranzactie tip = TipTranzactie.valueOf(scanner.next());

                // bytes 0-3: id (int, little-endian)
                byte[] idBytes = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(id).array();
                dos.write(idBytes);

                // bytes 4-11: suma (double, little-endian)
                byte[] sumaBytes = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(suma).array();
                dos.write(sumaBytes);

                // bytes 12-21: data (10 chars, US-ASCII, paddat cu spatii la dreapta)
                String dataPaddata = String.format("%-10s", data);
                byte[] dataBytes = dataPaddata.getBytes(StandardCharsets.US_ASCII);
                dos.write(dataBytes);

                // byte 22: tip (0=CREDIT, 1=DEBIT)
                byte tipByte = (byte) (tip == TipTranzactie.CREDIT ? 0 : 1);
                dos.writeByte(tipByte);

                // byte 23: status (0=PENDING - statusul initial la creare)
                dos.writeByte(StatusTranzactie.PENDING.getCod());

                // bytes 24-31: padding (8 octeti de 0)
                dos.write(new byte[8]);
            }
        }

        // procesarea comenzilor cu RandomAccessFile
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            while (scanner.hasNext()) {
                String comanda = scanner.next();

                switch (comanda) {
                    case "READ":
                        int idxRead = scanner.nextInt();
                        afiseazaInregistrare(raf, idxRead);
                        break;

                    case "UPDATE":
                        int idxUpdate = scanner.nextInt();
                        String statusStr = scanner.next();
                        StatusTranzactie statusNou = StatusTranzactie.valueOf(statusStr);

                        raf.seek((long) idxUpdate * RECORD_SIZE + 23);
                        raf.writeByte(statusNou.getCod());

                        System.out.println("Updated [" + idxUpdate + "]: " + statusNou.name());
                        break;

                    case "PRINT_ALL":
                        int totalInregistrari = (int) (raf.length() / RECORD_SIZE);
                        for (int i = 0; i < totalInregistrari; i++) {
                            afiseazaInregistrare(raf, i);
                        }
                        break;
                }
            }
        }

        scanner.close();
    }

    // metoda ajutatoare pentru citirea si afisarea unei inregistrari de la un index dat

    private static void afiseazaInregistrare(RandomAccessFile raf, int idx) throws IOException {
        raf.seek((long) idx * RECORD_SIZE);

        // tot blocul de 32 de octeti o singura data
        byte[] record = new byte[RECORD_SIZE];
        raf.readFully(record);

        // ByteBuffer pentru a extrage usor datele cu Little Endian
        ByteBuffer buffer = ByteBuffer.wrap(record).order(ByteOrder.LITTLE_ENDIAN);

        int id = buffer.getInt(); // citeste 4 bytes
        double suma = buffer.getDouble(); // citeste 8 bytes

        byte[] dataBytes = new byte[10];
        buffer.get(dataBytes); // citeste 10 bytes
        String data = new String(dataBytes, StandardCharsets.US_ASCII).trim(); // curatare de padding

        byte tipByte = buffer.get(); // citeste 1 byte
        TipTranzactie tip = (tipByte == 0) ? TipTranzactie.CREDIT : TipTranzactie.DEBIT;

        byte statusByte = buffer.get(); // citeste 1 byte
        StatusTranzactie status = StatusTranzactie.fromCod(statusByte);

        // buffer.get() pentru ultimii 8 bytes (padding)

        // Locale.US pentru suma cu punct
        System.out.println(String.format(Locale.US, "[%d] id=%d data=%s tip=%s suma=%.2f RON status=%s",
                idx, id, data, tip.name(), suma, status.name()));
    }
}