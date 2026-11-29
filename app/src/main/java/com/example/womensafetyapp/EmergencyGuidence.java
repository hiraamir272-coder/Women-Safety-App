package com.example.womensafetyapp;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class EmergencyGuidence extends AppCompatActivity {

    TextView btnEmergencyCall, btnEmergencyExit,
            btnDigitalSafety, btnWarningSigns,btnProtectSelf;
    Button         btnBackHome, btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_guidence);

        btnEmergencyCall = findViewById(R.id.btnEmergencyCall);
        btnEmergencyExit = findViewById(R.id.btnEmergencyExit);
        btnDigitalSafety = findViewById(R.id.btnDigitalSafety);
        btnWarningSigns = findViewById(R.id.btnWarningSigns);
        btnProtectSelf = findViewById(R.id.btnProtectSelf);
        btnBackHome = findViewById(R.id.btnBackHome);
        btnNext = findViewById(R.id.btnNext);

        // Emergency Services
        btnEmergencyCall.setOnClickListener(v ->
                showEmergencyServices());

        // Emergency Exit
        btnEmergencyExit.setOnClickListener(v ->
                showDialogue("Emergency Exit",
                        "• Identify nearby safe exits.\n\n" +
                                "• Move towards a safe and public place.\n\n" +
                                "• Avoid isolated areas.\n\n" +
                                "• Contact emergency services if needed."));

        // Digital Safety
        btnDigitalSafety.setOnClickListener(v ->
                showDialogue("Digital Safety",
                        "• Use strong passwords.\n\n" +
                                "• Enable two-step verification.\n\n" +
                                "• Never share your OTP.\n\n" +
                                "• If your account is hacked, " +
                                "change your password and save evidence.\n\n" +
                                "• Report cybercrime to NCCIA 1799."));

        // Warning Signs
        btnWarningSigns.setOnClickListener(v ->
                showDialogue("Recognize Warning Signs",
                        "• Notice threatening or unsafe behaviour.\n\n" +
                                "• Take uncomfortable situations seriously.\n\n" +
                                "• Move to a safe place.\n\n" +
                                "• Contact a trusted person for help."));

        // Protect Yourself
        btnProtectSelf.setOnClickListener(v ->
                showDialogue("Protect Yourself",
                        "• Stay aware of your surroundings.\n\n" +
                                "• Keep your phone accessible.\n\n" +
                                "• Share your location with a trusted person.\n\n" +
                                "• Seek help if you feel unsafe."));

        // Back to Home
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(
                    EmergencyGuidence.this,
                    SafePlaceAtivity.class);
            startActivity(intent);
            finish();
        });

        // Next Activity: Safety Tips
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(
                    EmergencyGuidence.this,
                    SafetyTips.class);
            startActivity(intent);
        });
    }

    // Emergency Services Dialogue
    private void showEmergencyServices() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 20, 30, 10);

        addContactRow(layout, "Police", "15");
        addContactRow(layout, "NCCIA", "1799");
        addContactRow(layout, "Ambulance / Rescue", "1122");

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Emergency Services")
                .setView(layout)
                .setNegativeButton("Close", (d, w) -> d.dismiss())
                .create();

        dialog.show();
    }

    // Contact Row
    private void addContactRow(LinearLayout layout,
                               String service, String number) {

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, 12, 0, 12);

        TextView info = new TextView(this);
        info.setText(service + "\n" + number);
        info.setTextSize(17);
        info.setTextColor(Color.rgb(136, 0, 68));
        info.setTypeface(null, android.graphics.Typeface.BOLD);

        LinearLayout.LayoutParams infoParams =
                new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1);

        row.addView(info, infoParams);

        Button callButton = new Button(this);
        callButton.setText("Call");
        callButton.setTextColor(Color.WHITE);
        callButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(201, 0, 104)));

        // Call button is display-only. No actual call.
        callButton.setOnClickListener(v ->
                Toast.makeText(this,
                        "Call option is for display only",
                        Toast.LENGTH_SHORT).show());

        row.addView(callButton);

        layout.addView(row);
    }

    // Common Dialogue for Guidance
    private void showDialogue(String title, String message) {

        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
