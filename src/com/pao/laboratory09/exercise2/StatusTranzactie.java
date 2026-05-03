package com.pao.laboratory09.exercise2;

public enum StatusTranzactie {
    PENDING((byte) 0),
    PROCESSED((byte) 1),
    REJECTED((byte) 2);

    private final byte cod;

    StatusTranzactie(byte cod) {
        this.cod = cod;
    }

    public byte getCod() {
        return cod;
    }

    public static StatusTranzactie fromCod(byte cod) {
        for (StatusTranzactie status : values()) {
            if (status.cod == cod) {
                return status;
            }
        }
        throw new IllegalArgumentException("Cod status invalid: " + cod);
    }
}