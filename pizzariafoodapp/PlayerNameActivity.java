package com.example.pizzariafoodapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;

public class PlayerNameActivity extends BaseActivity {

    EditText playerName;
    TextView welcomeText;
    TextView nameText;
    Button continueButton;
    Button playPokerButton;
    Player player;
    Hand hand;
    private AudioManager audioManager;
    private PopupWindow settingsPopup;
    private float currentBrightness = 0.5f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_name);
        startService(new Intent(this, BackgroundMusicService.class));

        // Original UI setup
        Typeface typeface = Typeface.createFromAsset(getAssets(), "PlayfairDisplay-Regular.otf");
        nameText = findViewById(R.id.name_text);
        nameText.setTypeface(typeface);
        welcomeText = findViewById(R.id.welcome_text);
        welcomeText.setTypeface(typeface);
        playerName = findViewById(R.id.player_name);
        playerName.setTypeface(typeface);
        continueButton = findViewById(R.id.continue_button2);
        continueButton.setTypeface(typeface);
        playPokerButton = findViewById(R.id.play_poker_button);
        playPokerButton.setTypeface(typeface);

        // Audio and brightness setup
        initializeAudioManager();
        setupSettingsButton();
        setInitialBrightness();
    }

    public void OnContinueButtonClicked(View button) {
        hideKeyboard();
        startGame(GameActivity.class);
    }

    public void OnPlayPokerButtonClicked(View button) {
        String name = playerName.getText().toString().trim();
        if (name.isEmpty()) {
            playerName.setError("Please enter your name!");
            return;
        }
        hideKeyboard();
        startGame(GamePokerActivity.class);
    }

    private void startGame(Class<?> gameClass) {
        String newPlayerName = playerName.getText().toString().trim();
        if (newPlayerName.isEmpty()) {
            newPlayerName = "Player 1"; // Default name
        }
        hand = new Hand();
        player = new Player(newPlayerName, hand);
        player.getWallet().setMoney(200);
        Intent intent = new Intent(this, gameClass);
        intent.putExtra("player", player);
        startActivity(intent);
    }

    private void hideKeyboard() {
        InputMethodManager inputManager = (InputMethodManager)
                getSystemService(Context.INPUT_METHOD_SERVICE);
        inputManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(),
                InputMethodManager.HIDE_NOT_ALWAYS);
    }

    private void setInitialBrightness() {
        WindowManager.LayoutParams layout = getWindow().getAttributes();
        layout.screenBrightness = currentBrightness;
        getWindow().setAttributes(layout);
    }

    private void initializeAudioManager() {
        audioManager = (AudioManager) getSystemService(AUDIO_SERVICE);
    }


    private void setupSettingsButton() {
        findViewById(R.id.settingsButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSettingsPopup();
            }
        });
    }

    private void showSettingsPopup() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View popupView = inflater.inflate(R.layout.popup_settings, null);

        settingsPopup = new PopupWindow(
                popupView,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
        );

        setupPopupControls(popupView);
        settingsPopup.showAtLocation(findViewById(R.id.settingsButton), Gravity.CENTER, 0, 0);
    }

    private void setupPopupControls(View popupView) {
        // Volume Up
        popupView.findViewById(R.id.btnVolumeUp).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adjustVolume(true);
            }
        });

        // Volume Down
        popupView.findViewById(R.id.btnVolumeDown).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adjustVolume(false);
            }
        });

        // Brightness Up
        popupView.findViewById(R.id.btnBrightnessUp).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adjustBrightness(true);
            }
        });

        // Brightness Down
        popupView.findViewById(R.id.btnBrightnessDown).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adjustBrightness(false);
            }
        });
    }

    private void adjustVolume(boolean increase) {
        int direction = increase ? AudioManager.ADJUST_RAISE : AudioManager.ADJUST_LOWER;
        audioManager.adjustStreamVolume(
                AudioManager.STREAM_MUSIC,
                direction,
                AudioManager.FLAG_SHOW_UI
        );
    }

    private void adjustBrightness(boolean increase) {
        WindowManager.LayoutParams layout = getWindow().getAttributes();
        if (layout.screenBrightness == -1) {
            currentBrightness = 0.5f;
        } else {
            currentBrightness = layout.screenBrightness;
        }

        currentBrightness += increase ? 0.1f : -0.1f;
        currentBrightness = Math.max(0.0f, Math.min(1.0f, currentBrightness));

        layout.screenBrightness = currentBrightness;
        getWindow().setAttributes(layout);
    }
    @Override
    protected void onDestroy() {
        stopService(new Intent(this, BackgroundMusicService.class));
        super.onDestroy();
    }
}
