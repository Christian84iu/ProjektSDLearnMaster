package com.designwerk.LearnMaster;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MenuActivity extends AppCompatActivity {

    Button btnTest;
    Button btnDecks;
    Button btnSettings;
    Button btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // ActionBar ausblenden
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        btnTest = findViewById(R.id.btn_test);
        btnDecks = findViewById(R.id.btn_decks);
        btnSettings = findViewById(R.id.btn_settings);
        btnExit = findViewById(R.id.btn_exit);

// 1. Button: startet  MainActivity
        btnTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        // 2. Button: Decks – noch ohne Funktion
        btnDecks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: später implementieren
            }
        });

        // 3. Button: Einstellungen – noch ohne Funktion
        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: später implementieren
            }
        });

        // 4. Button: Exit – App beenden
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // „sauberer“ Exit:
                finishAffinity(); // schließt alle Activities des Tasks
            }
        });

    }
}