package com.indriod.settings;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Switch;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class MainActivity extends Activity {
    private SharedPreferences prefs;
    private Switch privacyGuardSwitch;
    private Switch performanceModeSwitch;
    private Switch batteryOptimizerSwitch;
    private TextView versionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = PreferenceManager.getDefaultSharedPreferences(this);

        initViews();
        loadSettings();
        setupListeners();
    }

    private void initViews() {
        privacyGuardSwitch = findViewById(R.id.privacy_guard_switch);
        performanceModeSwitch = findViewById(R.id.performance_mode_switch);
        batteryOptimizerSwitch = findViewById(R.id.battery_optimizer_switch);
        versionText = findViewById(R.id.version_text);

        versionText.setText("Indriod OS 1.0.0 \"Genesis\"");
    }

    private void loadSettings() {
        privacyGuardSwitch.setChecked(prefs.getBoolean("privacy_guard", true));
        performanceModeSwitch.setChecked(prefs.getBoolean("performance_mode", false));
        batteryOptimizerSwitch.setChecked(prefs.getBoolean("battery_optimizer", true));
    }

    private void setupListeners() {
        privacyGuardSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("privacy_guard", isChecked).apply();
            showToast("Privacy Guard " + (isChecked ? "enabled" : "disabled"));
        });

        performanceModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("performance_mode", isChecked).apply();
            showToast("Performance Mode " + (isChecked ? "enabled" : "disabled"));
        });

        batteryOptimizerSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("battery_optimizer", isChecked).apply();
            showToast("Battery Optimizer " + (isChecked ? "enabled" : "disabled"));
        });

        findViewById(R.id.interface_settings).setOnClickListener(v ->
            showToast("Interface settings coming soon"));

        findViewById(R.id.system_info).setOnClickListener(v ->
            showToast("System info coming soon"));
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
