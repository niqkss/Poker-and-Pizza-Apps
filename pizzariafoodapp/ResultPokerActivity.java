package com.example.pizzariafoodapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ResultPokerActivity extends BaseActivity {

    private TextView playerName;
    private TextView pokerResult;
    private TextView computerName;
    private GameMaster gameMaster;
    private Button playAgainButton;
    private Button finishButton;
    private RecyclerView playerCardsRecyclerView;
    private RecyclerView computerCardsRecyclerView;
    private ImageAdapter playerImageAdapter;
    private ImageAdapter computerImageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_poker);

        initializeViews();
        setupTypeface();
        setupGameMaster();
        setupRecyclerViews();
        updateUI();
    }

    private void initializeViews() {
        playerName = findViewById(R.id.player_poker_name_result);
        computerName = findViewById(R.id.computer_poker_name);
        pokerResult = findViewById(R.id.poker_result_screen);
        playAgainButton = findViewById(R.id.poker_play_again);
        finishButton = findViewById(R.id.finish_button);
        playerCardsRecyclerView = findViewById(R.id.player_cards_recyclerview);
        computerCardsRecyclerView = findViewById(R.id.computer_cards_recyclerview);
    }

    private void setupTypeface() {
        Typeface typeface = Typeface.createFromAsset(getAssets(), "PlayfairDisplay-Regular.otf");
        playerName.setTypeface(typeface);
        computerName.setTypeface(typeface);
        pokerResult.setTypeface(typeface);
        playAgainButton.setTypeface(typeface);
        finishButton.setTypeface(typeface);
    }

    private void setupGameMaster() {
        Intent intent = getIntent();
        gameMaster = (GameMaster) intent.getSerializableExtra("gameMaster");
        if (gameMaster == null) {
            throw new IllegalStateException("GameMaster cannot be null");
        }
    }

    private void setupRecyclerViews() {
        playerCardsRecyclerView.setLayoutManager(new GridLayoutManager(this, 5)); // 5 columns for player cards
        computerCardsRecyclerView.setLayoutManager(new GridLayoutManager(this, 5)); // 5 columns for computer cards

        playerImageAdapter = new ImageAdapter(this, gameMaster.getPlayer().getHand());
        computerImageAdapter = new ImageAdapter(this, gameMaster.getComputer().getHand());

        playerCardsRecyclerView.setAdapter(playerImageAdapter);
        computerCardsRecyclerView.setAdapter(computerImageAdapter);
    }

    private void updateUI() {
        playerName.setText(gameMaster.getPlayer().getName());
        pokerResult.setText(gameMaster.getGameStatus());

        if (gameMaster.gameOver()) {
            playAgainButton.setText(R.string.start_screen_text);
        }
    }

    public void onPokerPlayAgainButtonClicked(View button) {
        gameMaster.getPlayer().getHand().clearHand();
        gameMaster.getPlayer().getHand().setHighestPokerCard(0);

        if (!gameMaster.gameOver()) {
            gameMaster.getPlayer().setWinner(false);
            gameMaster.getComputer().setWinner(false);
            Intent intent = new Intent(this, GamePokerActivity.class);
            intent.putExtra("player", gameMaster.getPlayer());
            startActivity(intent);
        } else {
            Intent intent = new Intent(this, WelcomeActivity.class);
            startActivity(intent);
        }
    }

    public void onFinishButtonClicked(View button) {
        Intent intent = new Intent(this, PokerGameOverActivity.class);
        intent.putExtra("player", gameMaster.getPlayer());
        startActivity(intent); // Fixed typo
    }
}