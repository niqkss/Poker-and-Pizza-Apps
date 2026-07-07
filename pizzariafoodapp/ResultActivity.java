package com.example.pizzariafoodapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ResultActivity extends BaseActivity {

    private TextView playerName;
    private TextView computerName;
    private TextView gameState;
    private TextView playerScore;
    private TextView computerScore;
    private Button playAgainButton;
    private Button returnToStartButton;
    private RecyclerView gridViewPlayer;
    private RecyclerView gridViewComputer;
    private ImageAdapter playerImageAdapter;
    private ImageAdapter computerImageAdapter;
    private GameMaster gameMaster;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        initializeViews();
        setupTypeface();
        setupGameMaster();
        setupRecyclerViews();
        updateUI();
    }

    private void initializeViews() {
        playerName = findViewById(R.id.result_player_name);
        computerName = findViewById(R.id.result_computer_name);
        gameState = findViewById(R.id.result_game_status_message);
        playAgainButton = findViewById(R.id.play_again_button);
        returnToStartButton = findViewById(R.id.start_button);
        gridViewPlayer = findViewById(R.id.result_gridview_player);
        gridViewComputer = findViewById(R.id.result_gridview_computer);
        playerScore = findViewById(R.id.player_score);
        computerScore = findViewById(R.id.computer_score);
    }

    private void setupTypeface() {
        Typeface typeface = Typeface.createFromAsset(getAssets(), "PlayfairDisplay-Regular.otf");
        playerName.setTypeface(typeface);
        computerName.setTypeface(typeface);
        gameState.setTypeface(typeface);
        playAgainButton.setTypeface(typeface);
        returnToStartButton.setTypeface(typeface);
        playerScore.setTypeface(typeface);
        computerScore.setTypeface(typeface);
    }

    private void setupGameMaster() {
        Intent intent = getIntent();
        gameMaster = (GameMaster) intent.getSerializableExtra("gameMaster");
        if (gameMaster == null) {
            throw new IllegalStateException("GameMaster cannot be null");
        }
    }

    private void setupRecyclerViews() {
        gridViewPlayer.setLayoutManager(new GridLayoutManager(this, 3)); // 3 columns
        gridViewComputer.setLayoutManager(new GridLayoutManager(this, 3)); // 3 columns

        playerImageAdapter = new ImageAdapter(this, gameMaster.getPlayer().getHand());
        computerImageAdapter = new ImageAdapter(this, gameMaster.getComputer().getHand());

        gridViewPlayer.setAdapter(playerImageAdapter);
        gridViewComputer.setAdapter(computerImageAdapter);
    }

    private void updateUI() {
        playerName.setText(gameMaster.getPlayer().getName() + ": " + gameMaster.getPlayer().getHandValue());
        computerName.setText("Computer: " + gameMaster.getComputer().computerHandValue());
        gameState.setText(gameMaster.getGameStatus());
        playerScore.setText("Player score: " + String.valueOf(gameMaster.getScore().getPlayerScore()));
        computerScore.setText("Computer score: " + String.valueOf(gameMaster.getScore().getComputerScore()));
    }

    public void onPlayAgainButtonClicked(View button) {
        gameMaster.getPlayer().getHand().clearHand();
        gameMaster.getPlayer().setHoldStatus(false);
        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("player", gameMaster.getPlayer());
        intent.putExtra("score", gameMaster.getScore());
        startActivity(intent);
    }

    public void onStartButtonClicked(View button) {
        Intent intent = new Intent(this, BlackJackGameOverActivity.class);
        intent.putExtra("gameMaster", gameMaster);
        startActivity(intent);
    }
}