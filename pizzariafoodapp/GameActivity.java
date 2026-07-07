package com.example.pizzariafoodapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class GameActivity extends BaseActivity {

    private TextView playerName;
    private TextView computerName;
    private TextView computerStatus;
    private Button hitButton;
    private Button holdButton;
    private RecyclerView gridViewPlayer;
    private RecyclerView gridViewComputer;
    private Deck deck;
    private Player player;
    private Hand computerHand;
    private Computer computer;
    private GameMaster gameMaster;
    private ImageAdapter playerImageAdapter;
    private ComputerImageAdaptor computerImageAdapter;
    private Score score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        initializeViews();
        setupTypeface();
        setupGame();
        updateUI();
    }

    private void initializeViews() {
        gridViewPlayer = findViewById(R.id.gridview_player);
        gridViewComputer = findViewById(R.id.result_gridview_computer);
        hitButton = findViewById(R.id.hit_button);
        holdButton = findViewById(R.id.hold_button);
        playerName = findViewById(R.id.player_name);
        computerName = findViewById(R.id.computer_name);
        computerStatus = findViewById(R.id.computer_status);
    }

    private void setupTypeface() {
        Typeface typeface = Typeface.createFromAsset(getAssets(), "PlayfairDisplay-Regular.otf");
        hitButton.setTypeface(typeface);
        holdButton.setTypeface(typeface);
        playerName.setTypeface(typeface);
        computerName.setTypeface(typeface);
        computerStatus.setTypeface(typeface);
    }

    private void setupGame() {
        deck = new Deck();
        deck.populateDeck();
        deck.shuffle();

        Intent intent = getIntent();
        player = (Player) intent.getSerializableExtra("player");
        computerHand = new Hand();
        computer = new Computer(computerHand);
        score = (Score) intent.getSerializableExtra("score");
        if (score == null) {
            score = new Score();
        }

        gameMaster = new GameMaster(player, computer, score);
        deck.deal(player.getHand());
        deck.deal(player.getHand());
        deck.deal(computerHand);
        deck.deal(computerHand);

        playerImageAdapter = new ImageAdapter(this, player.getHand());
        computerImageAdapter = new ComputerImageAdaptor(this, computerHand);

        gridViewPlayer.setLayoutManager(new GridLayoutManager(this, 5)); // 5 columns
        gridViewComputer.setLayoutManager(new GridLayoutManager(this, 5)); // 5 columns

        gridViewPlayer.setAdapter(playerImageAdapter);
        gridViewComputer.setAdapter(computerImageAdapter);
    }

    private void updateUI() {
        playerName.setText(player.getName());
        computerStatus.setText(computer.getComputerStatus());
    }

    public void onHitButtonClicked(View button) {
        deck.deal(player.getHand());
        playerImageAdapter.notifyDataSetChanged();
        computer.computerTakeCard(deck);
        computerImageAdapter.notifyDataSetChanged();
        computerStatus.setText(computer.getComputerStatus());
        gameMaster.checkWinner();

        if (gameMaster.getWinState()) {
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("gameMaster", gameMaster);
            startActivity(intent);
        }
    }

    public void onHoldButtonClicked(View button) {
        player.setHoldStatus(true);
        computer.computerTakeCard(deck);
        computerImageAdapter.notifyDataSetChanged();
        computerStatus.setText(computer.getComputerStatus());
        gameMaster.checkWinner();

        if (gameMaster.getWinState()) {
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("gameMaster", gameMaster);
            startActivity(intent);
        }
    }
}