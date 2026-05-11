package com.pao.laboratory11.exercise2;

// se defineste modelul de date pentru tranzactia cu cont
public class AccountTransaction {
    private final int id;
    private final double amount;
    private final String date;
    private final String country;
    private final String channel;
    private final String accountId;

    // se initializeaza campurile specifice prin constructor
    public AccountTransaction(int id, double amount, String date, String country, String channel, String accountId) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.country = country;
        this.channel = channel;
        this.accountId = accountId;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getChannel() { return channel; }
    public String getAccountId() { return accountId; }
}