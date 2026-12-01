package com.example.womensafetyapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.Button;
public class PersonalSafetyandAwareness extends AppCompatActivity {
    TextView backButton,btnPersonalSafety;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_safetyand_awareness);
        TextView btnPersonalSafety = findViewById(R.id.btnPersonalSafety);

        btnPersonalSafety.setOnClickListener(v -> {
            Intent intent = new Intent(PersonalSafetyandAwareness.this, SelfDefenseActivity.class);
            startActivity(intent);
        });

        backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PersonalSafetyandAwareness.this, SafetyTips.class);
                startActivity(intent);
                finish();
            }
        });
    }
}