package com.example.pizzariafoodapp;

import java.io.Serializable;

public class Score implements Serializable {

    private int playerScore;
    private int computerScore;

    public Score() {
        this.playerScore = 0;
        this.computerScore = 0;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public void setComputerScore(int computerScore) {
        this.computerScore = computerScore;
    }

    public void addPointPlayer() {
        this.playerScore++;
    }

    public void addPointComputer() {
        this.computerScore++;
    }

    public void resetScores() {
        this.playerScore = 0;
        this.computerScore = 0;
    }

    public String getWinner() {
        if (playerScore > computerScore) {
            return "Player wins!";
        } else if (computerScore > playerScore) {
            return "Computer wins!";
        } else {
            return "It's a tie!";
        }
    }

    @Override
    public String toString() {
        return "Player Score: " + playerScore + ", Computer Score: " + computerScore;
    }
}