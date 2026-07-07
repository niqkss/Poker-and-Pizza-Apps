package com.example.pizzariafoodapp;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;

public class Player implements Serializable {

    private final String name;
    private Hand hand;
    private boolean holdStatus;
    private Wallet wallet;
    private boolean winner;

    public Player(String name, Hand hand) {
        if (name == null || name.trim().isEmpty() || hand == null) {
            throw new IllegalArgumentException("Name cannot be empty and hand cannot be null");
        }
        this.name = name;
        this.hand = hand;
        this.holdStatus = false;
        this.wallet = new Wallet();
        this.winner = false;
    }

    public boolean isWinner() {
        return winner;
    }

    public void setWinner(boolean winner) {
        this.winner = winner;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        if (wallet == null) {
            throw new IllegalArgumentException("Wallet cannot be null");
        }
        this.wallet = wallet;
    }

    public boolean getHoldStatus() {
        return holdStatus;
    }

    public void setHoldStatus(boolean holdStatus) {
        this.holdStatus = holdStatus;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void setHand(Hand hand) {
        if (hand == null) {
            throw new IllegalArgumentException("Hand cannot be null");
        }
        this.hand = hand;
    }

    public Integer getHandValue() {
        return hand.getHandValue();
    }

    public String checkWinnings() {
        double money = wallet.getMoney();
        StringBuilder result = new StringBuilder("You finished with ");
        result.append(formatCurrency(money)).append(". ");

        if (money == 200) {
            result.append("You broke even");
        } else if (money > 200) {
            result.append("Well done. You won ").append(formatCurrency(money - 200));
        } else {
            result.append("Bad luck, you lost ").append(formatCurrency(200 - money));
        }

        return result.toString();
    }

    private String formatCurrency(double amount) {
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("ms-MY")); // Use Locale.MY
        return currencyFormatter.format(amount);
    }
}