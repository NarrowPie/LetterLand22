package com.example.letterland;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class AdminActivity extends AppCompatActivity {

    private long lastClickTime = 0;
    private AlertDialog pinDialog;
    private AlertDialog wipePinDialog;
    private AlertDialog ttsDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        MaterialButton btnBack = findViewById(R.id.btnBack);
        MaterialButton btnChangePin = findViewById(R.id.btnChangePin);
        MaterialButton btnAdminUserLogs = findViewById(R.id.btnAdminUserLogs);
        MaterialButton btnAdminPlayerLogs = findViewById(R.id.btnAdminPlayerLogs);
        MaterialButton btnQuizScores = findViewById(R.id.btnQuizScores);
        MaterialButton btnAdminAddObject = findViewById(R.id.btnAdminAddObject);
        MaterialButton btnEditAlmanac = findViewById(R.id.btnEditAlmanac);
        MaterialButton btnDeletedLogs = findViewById(R.id.btnDeletedLogs);
        MaterialButton btnManageStorage = findViewById(R.id.btnManageStorage);
        MaterialButton btnAdminTTS = findViewById(R.id.btnAdminTTS);

        btnBack.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            finish();
        });

        btnChangePin.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            showChangePinDialog();
        });

        btnAdminUserLogs.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            if (hasActiveProfile()) {
                startActivity(new Intent(AdminActivity.this, UserLogsActivity.class));
            }
        });

        btnAdminPlayerLogs.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            startActivity(new Intent(AdminActivity.this, PlayerLogsActivity.class));
        });

        btnQuizScores.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            if (hasActiveProfile()) {
                startActivity(new Intent(AdminActivity.this, QuizRecordActivity.class));
            }
        });

        btnAdminAddObject.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            if (hasActiveProfile()) {
                startActivity(new Intent(AdminActivity.this, AddObjectActivity.class));
            }
        });

        btnEditAlmanac.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            if (hasActiveProfile()) {
                startActivity(new Intent(AdminActivity.this, EditAlmanacActivity.class));
            }
        });

        btnDeletedLogs.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            startActivity(new Intent(AdminActivity.this, DeletedLogsActivity.class));
        });

        btnManageStorage.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            showConfirmWipeDialog();
        });

        btnAdminTTS.setOnClickListener(v -> {
            if (isSpamClick()) return;
            SoundManager.getInstance(this).playClick();
            showLanguageDialog();
        });
    }

    private boolean isSpamClick() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastClickTime < 500) {
            return true;
        }
        lastClickTime = currentTime;
        return false;
    }

    private boolean hasActiveProfile() {
        SharedPreferences prefs = getSharedPreferences("LetterLandMemory", MODE_PRIVATE);
        String activePlayer = prefs.getString("ACTIVE_PROFILE", "");

        if (activePlayer.isEmpty()) {
            Toast.makeText(this, getString(R.string.toast_admin_select_player), Toast.LENGTH_LONG).show();
            return false;
        }
        return true;
    }

    private void showChangePinDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_reset_pin, null);
        pinDialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .create();

        if (pinDialog.getWindow() != null) {
            pinDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etCurrentPin = dialogView.findViewById(R.id.etCurrentPin);
        EditText etNewPin = dialogView.findViewById(R.id.etNewPin);

        dialogView.findViewById(R.id.btnCancelReset).setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            pinDialog.dismiss();
        });

        dialogView.findViewById(R.id.btnConfirmReset).setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();

            String currentEntered = etCurrentPin.getText().toString();
            String newPinEntered = etNewPin.getText().toString();

            SharedPreferences prefs = getSharedPreferences("LetterLandMemory", MODE_PRIVATE);
            String savedPin = prefs.getString("ADMIN_PIN", "1234");

            if (!currentEntered.equals(savedPin)) {
                Toast.makeText(this, getString(R.string.toast_current_pin_incorrect), Toast.LENGTH_SHORT).show();
            } else if (newPinEntered.length() < 4) {
                Toast.makeText(this, getString(R.string.toast_new_pin_length), Toast.LENGTH_SHORT).show();
            } else {
                prefs.edit().putString("ADMIN_PIN", newPinEntered).apply();
                Toast.makeText(this, getString(R.string.toast_pin_updated), Toast.LENGTH_SHORT).show();
                pinDialog.dismiss();
            }
        });

        pinDialog.show();
    }

    private void showConfirmWipeDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_admin_pin, null);

        wipePinDialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .create();

        if (wipePinDialog.getWindow() != null) {
            wipePinDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etAdminPin = dialogView.findViewById(R.id.etAdminPin);
        MaterialButton btnCancelPin = dialogView.findViewById(R.id.btnCancelPin);
        MaterialButton btnConfirmPin = dialogView.findViewById(R.id.btnConfirmPin);

        btnCancelPin.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            wipePinDialog.dismiss();
        });

        btnConfirmPin.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();

            String enteredPin = etAdminPin.getText().toString();
            SharedPreferences prefs = getSharedPreferences("LetterLandMemory", MODE_PRIVATE);
            String savedPin = prefs.getString("ADMIN_PIN", "1234");

            if (enteredPin.equals(savedPin)) {
                wipePinDialog.dismiss();
                startActivity(new Intent(AdminActivity.this, StorageManagementActivity.class));
            } else {
                Toast.makeText(this, "Incorrect PIN. Action blocked.", Toast.LENGTH_SHORT).show();
                etAdminPin.setText("");
            }
        });

        wipePinDialog.show();
    }

    private void showLanguageDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_tts_language, null);
        ttsDialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .create();

        if (ttsDialog.getWindow() != null) {
            ttsDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        RadioGroup rgLanguageOptions = dialogView.findViewById(R.id.rgLanguageOptions);
        RadioButton rbUs = dialogView.findViewById(R.id.rbUsAccent);
        RadioButton rbUk = dialogView.findViewById(R.id.rbUkAccent);
        RadioButton rbAu = dialogView.findViewById(R.id.rbAuAccent);
        RadioButton rbPh = dialogView.findViewById(R.id.rbPhAccent); // Added Reference
        MaterialButton btnCancel = dialogView.findViewById(R.id.btnCancelLanguage);
        MaterialButton btnConfirm = dialogView.findViewById(R.id.btnConfirmLanguage);

        // Pre-select the saved preference (defaults to US)
        SharedPreferences prefs = getSharedPreferences("LetterLandMemory", MODE_PRIVATE);
        String currentAccent = prefs.getString("TTS_ACCENT", "US");

        if (currentAccent.equals("UK")) {
            rbUk.setChecked(true);
        } else if (currentAccent.equals("AU")) {
            rbAu.setChecked(true);
        } else if (currentAccent.equals("PH")) {
            rbPh.setChecked(true); // Pre-check Filipino if saved
        } else {
            rbUs.setChecked(true);
        }

        btnCancel.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            ttsDialog.dismiss();
        });

        btnConfirm.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();

            String selectedAccent = "US";
            int checkedId = rgLanguageOptions.getCheckedRadioButtonId();

            if (checkedId == R.id.rbUkAccent) {
                selectedAccent = "UK";
            } else if (checkedId == R.id.rbAuAccent) {
                selectedAccent = "AU";
            } else if (checkedId == R.id.rbPhAccent) {
                selectedAccent = "PH";
            }


            prefs.edit().putString("TTS_ACCENT", selectedAccent).apply();
            Toast.makeText(this, "Accent updated successfully!", Toast.LENGTH_SHORT).show();
            ttsDialog.dismiss();
        });

        ttsDialog.show();
    }

    @Override
    protected void onDestroy() {
        if (pinDialog != null && pinDialog.isShowing()) {
            pinDialog.dismiss();
        }
        if (wipePinDialog != null && wipePinDialog.isShowing()) {
            wipePinDialog.dismiss();
        }
        if (ttsDialog != null && ttsDialog.isShowing()) {
            ttsDialog.dismiss();
        }
        super.onDestroy();
    }
}