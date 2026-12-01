package com.example.womensafetyapp;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.Intent;
import android.widget.Button;

public class SafetyTips extends AppCompatActivity {

    TextView btnHeartNotice, btnAccidentNotice;
    Button btnBack,btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_safety_tips);

        btnHeartNotice = findViewById(R.id.btnHeartNotice);
        btnAccidentNotice = findViewById(R.id.btnAccidentNotice);
        btnBack = findViewById(R.id.btnBack);
        btnNext=findViewById(R.id.btnNext);
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(SafetyTips.this, PersonalSafetyandAwareness.class);
            startActivity(intent);
        });

        // Heart Patient Notice
        btnHeartNotice.setOnClickListener(v -> {

            String message =
                    "1. Call emergency services (1122) immediately.\n\n" +
                            "2. Help the patient sit comfortably and remain calm.\n\n" +
                            "3. Loosen tight clothing and avoid unnecessary movement.\n\n" +
                            "4. Give only medicines prescribed for that patient; do not give food or drink if seriously unwell.\n\n" +
                            "5. Monitor breathing and responsiveness. If the patient becomes unresponsive and is not breathing normally, follow the emergency operator's CPR instructions.";

            new AlertDialog.Builder(SafetyTips.this)
                    .setTitle("Heart Patient Emergency")
                    .setMessage(message)
                    .setPositiveButton("Close", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        // Accident Notice
        btnAccidentNotice.setOnClickListener(v -> {

            String message =
                    "1. Call Rescue 1122 immediately.\n\n" +
                            "2. Apply gentle, firm pressure with a clean cloth to control bleeding, unless an object is embedded.\n\n" +
                            "3. Do not remove embedded objects or press directly on them.\n\n" +
                            "4. Keep the injured person still and avoid moving their head or neck unnecessarily.\n\n" +
                            "5. Monitor breathing and responsiveness until help arrives.";

            new AlertDialog.Builder(SafetyTips.this)
                    .setTitle("Accident Emergency")
                    .setMessage(message)
                    .setPositiveButton("Close", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        // Back to Emergency Guidance
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(
                    SafetyTips.this,
                    EmergencyGuidence.class);
            startActivity(intent);
            finish();
        });
    }
}
