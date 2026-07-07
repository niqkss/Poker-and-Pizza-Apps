package com.example.pizzariafoodapp;

public enum SuitType {
    HEARTS(0, "Hearts"),
    DIAMONDS(1, "Diamonds"),
    SPADES(2, "Spades"),
    CLUBS(3, "Clubs");

    private final int value;
    public final String type;

    SuitType(int value, String type) {
        this.value = value;
        this.type = type;
    }

    public int getValue() {
        return value;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return type;
    }

    /**
     * Returns the SuitType corresponding to the given value.
     *
     * @param value the value to look up
     * @return the corresponding SuitType, or null if not found
     */
    public static SuitType fromValue(int value) {
        for (SuitType suit : SuitType.values()) {
            if (suit.getValue() == value) {
                return suit;
            }
        }
        return null;
    }

    /**
     * Returns the SuitType corresponding to the given type name.
     *
     * @param type the type name to look up
     * @return the corresponding SuitType, or null if not found
     */
    public static SuitType fromType(String type) {
        for (SuitType suit : SuitType.values()) {
            if (suit.getType().equalsIgnoreCase(type)) {
                return suit;
            }
        }
        return null;
    }
}