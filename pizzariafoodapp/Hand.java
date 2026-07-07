package com.example.pizzariafoodapp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hand implements Serializable {

    private final List<Card> cardsHeld;
    private String pokerWinMessage;
    private int highestPokerCard;

    public Hand() {
        this.cardsHeld = new ArrayList<>();
        this.pokerWinMessage = "";
        this.highestPokerCard = 0;
    }

    public int getHighestPokerCard() {
        return highestPokerCard;
    }

    public void setHighestPokerCard(int highestPokerCard) {
        this.highestPokerCard = highestPokerCard;
    }

    public String getPokerWinMessage() {
        return pokerWinMessage;
    }

    public void setPokerWinMessage(String pokerWinMessage) {
        this.pokerWinMessage = pokerWinMessage;
    }

    public List<Card> getCardsHeld() {
        return cardsHeld;
    }

    public void addCards(Card card) {
        if (card != null) {
            cardsHeld.add(card);
        }
    }

    public int getHandSize() {
        return cardsHeld.size();
    }

    public void clearHand() {
        cardsHeld.clear();
    }

    public int getHandValue() {
        int lowScore = 0;
        int highScore = 0;
        for (Card card : cardsHeld) {
            lowScore += card.getCardValue().getValue();
            highScore += card.getCardValue().getValue();
        }
        highScore += 10;
        return (checkAces() && highScore <= 21) ? highScore : lowScore;
    }

    public boolean checkAces() {
        return cardsHeld.stream().anyMatch(card -> card.getCardValue() == CardValue.ACE);
    }

    public String viewCards() {
        List<String> cards = new ArrayList<>();
        for (Card card : cardsHeld) {
            cards.add(card.prettyName());
        }
        return String.join("\n", cards);
    }

    public String viewComputerCards() {
        List<String> cards = new ArrayList<>();
        for (int i = 0; i < cardsHeld.size(); i++) {
            if (i == 0) {
                cards.add(cardsHeld.get(i).hideCard());
            } else {
                cards.add(cardsHeld.get(i).prettyName());
            }
        }
        return String.join("\n", cards);
    }

    public List<String> pictureIDs() {
        List<String> cards = new ArrayList<>();
        for (Card card : cardsHeld) {
            cards.add(card.getCardPicture());
        }
        return cards;
    }

    public Map<CardValue, Integer> checkDuplicateCardValues() {
        Map<CardValue, Integer> cardValueCount = new HashMap<>();
        for (Card card : cardsHeld) {
            cardValueCount.merge(card.getCardValue(), 1, Integer::sum);
        }
        return cardValueCount;
    }

    public int highCard(Map<CardValue, Integer> cardsToCheck, int cardCount) {
        return cardsToCheck.entrySet().stream()
                .filter(entry -> entry.getValue() == cardCount)
                .map(entry -> entry.getKey().getPokerValue())
                .max(Integer::compareTo)
                .orElse(0);
    }

    public int checkHand() {
        int result = 1;
        int highestCard;
        Map<CardValue, Integer> checkPairs = checkDuplicateCardValues();
        List<Integer> cardCountArray = new ArrayList<>(checkPairs.values());
        cardCountArray.sort(Collections.reverseOrder());
        setPokerWinMessage("a High Card");

        if (checkRoyalFlush()) {
            setPokerWinMessage("a Royal Flush");
            highestCard = highCard(checkPairs, 1);
            setHighestPokerCard(highestCard);
            result = 10;
        } else if (checkFlush() && checkStraight()) {
            setPokerWinMessage("a Straight Flush");
            highestCard = highCard(checkPairs, 1);
            setHighestPokerCard(highestCard);
            result = 9;
        } else if (cardCountArray.contains(4)) {
            setPokerWinMessage("Four of a Kind");
            highestCard = highCard(checkPairs, 4);
            setHighestPokerCard(highestCard);
            result = 8;
        } else if (cardCountArray.contains(3) && cardCountArray.contains(2)) {
            setPokerWinMessage("a Full House");
            highestCard = highCard(checkPairs, 3);
            setHighestPokerCard(highestCard);
            result = 7;
        } else if (checkFlush()) {
            setPokerWinMessage("a Flush");
            highestCard = highCard(checkPairs, 1);
            setHighestPokerCard(highestCard);
            result = 6;
        } else if (checkStraight()) {
            setPokerWinMessage("a Straight");
            highestCard = highCard(checkPairs, 1);
            setHighestPokerCard(highestCard);
            result = 5;
        } else if (cardCountArray.contains(3)) {
            setPokerWinMessage("Three of a Kind");
            highestCard = highCard(checkPairs, 3);
            setHighestPokerCard(highestCard);
            result = 4;
        } else if (cardCountArray.contains(2)) {
            long numberOfTwos = cardCountArray.stream().filter(count -> count == 2).count();
            if (numberOfTwos == 2) {
                setPokerWinMessage("Two Pairs");
                highestCard = highCard(checkPairs, 2);
                setHighestPokerCard(highestCard);
                result = 3;
            } else if (numberOfTwos == 1) {
                setPokerWinMessage("One Pair");
                highestCard = highCard(checkPairs, 2);
                setHighestPokerCard(highestCard);
                result = 2;
            } else {
                highestCard = highCard(checkPairs, 1);
                setHighestPokerCard(highestCard);
                result = 1;
            }
        } else {
            highestCard = highCard(checkPairs, 1);
            setHighestPokerCard(highestCard);
        }
        return result;
    }

    public boolean checkFlush() {
        if (cardsHeld.isEmpty()) return false;
        Card checkCard = cardsHeld.get(0);
        return cardsHeld.stream().allMatch(card -> card.getSuitType() == checkCard.getSuitType());
    }

    public boolean checkStraight() {
        List<Integer> cardValues = new ArrayList<>();
        for (Card card : cardsHeld) {
            cardValues.add(card.getPokerValue());
        }
        Collections.sort(cardValues);
        if (cardValues.containsAll(List.of(14, 2, 3, 4, 5))) {
            return true;
        }
        int firstCardValue = cardValues.get(0);
        for (int i = 1; i < cardValues.size(); i++) {
            if (cardValues.get(i) != firstCardValue + i) {
                return false;
            }
        }
        return true;
    }

    public boolean checkRoyalFlush() {
        return checkFlush() && cardsHeld.stream()
                .map(Card::getCardValue)
                .allMatch(value -> value == CardValue.TEN ||
                        value == CardValue.JACK ||
                        value == CardValue.QUEEN ||
                        value == CardValue.KING ||
                        value == CardValue.ACE);
    }
}