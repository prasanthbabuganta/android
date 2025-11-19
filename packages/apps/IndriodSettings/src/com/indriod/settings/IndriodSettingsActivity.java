package com.indriod.settings;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Main settings activity for Indriod OS
 * Provides quick access to Indriod-specific settings and customizations
 */
public class IndriodSettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        setupInterfaceCategory();
        setupSystemCategory();
        setupPrivacyCategory();
        setupAboutSection();
    }

    private void setupInterfaceCategory() {
        LinearLayout statusBarItem = findViewById(R.id.status_bar_item);
        LinearLayout quickSettingsItem = findViewById(R.id.quick_settings_item);
        LinearLayout navigationItem = findViewById(R.id.navigation_item);

        setPreferenceText(statusBarItem, R.string.status_bar_title, R.string.status_bar_summary);
        setPreferenceText(quickSettingsItem, R.string.quick_settings_title, R.string.quick_settings_summary);
        setPreferenceText(navigationItem, R.string.navigation_title, R.string.navigation_summary);

        statusBarItem.setOnClickListener(v -> openSystemSettings(Settings.ACTION_SETTINGS));
        quickSettingsItem.setOnClickListener(v -> openSystemSettings(Settings.ACTION_SETTINGS));
        navigationItem.setOnClickListener(v -> openSystemSettings(Settings.ACTION_SETTINGS));
    }

    private void setupSystemCategory() {
        LinearLayout performanceItem = findViewById(R.id.performance_item);
        LinearLayout batteryItem = findViewById(R.id.battery_item);

        setPreferenceText(performanceItem, R.string.performance_title, R.string.performance_summary);
        setPreferenceText(batteryItem, R.string.battery_title, R.string.battery_summary);

        performanceItem.setOnClickListener(v -> openSystemSettings(Settings.ACTION_SETTINGS));
        batteryItem.setOnClickListener(v -> openSystemSettings(Settings.ACTION_BATTERY_SAVER_SETTINGS));
    }

    private void setupPrivacyCategory() {
        LinearLayout privacyGuardItem = findViewById(R.id.privacy_guard_item);

        setPreferenceText(privacyGuardItem, R.string.privacy_guard_title, R.string.privacy_guard_summary);

        privacyGuardItem.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Settings.ACTION_PRIVACY_SETTINGS);
                startActivity(intent);
            } catch (Exception e) {
                openSystemSettings(Settings.ACTION_SETTINGS);
            }
        });
    }

    private void setPreferenceText(View preferenceView, int titleResId, int summaryResId) {
        TextView titleView = preferenceView.findViewById(R.id.preference_title);
        TextView summaryView = preferenceView.findViewById(R.id.preference_summary);
        titleView.setText(titleResId);
        summaryView.setText(summaryResId);
    }

    private void setupAboutSection() {
        TextView versionText = findViewById(R.id.version_text);
        TextView buildDateText = findViewById(R.id.build_date_text);

        // Set Indriod version
        String version = "1.0.0 \"Genesis\"";
        versionText.setText(version);

        // Set build date
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        String buildDate = dateFormat.format(new Date());
        buildDateText.setText(buildDate);

        // About item click - show more details
        LinearLayout aboutItem = findViewById(R.id.about_item);
        aboutItem.setOnClickListener(v -> openSystemSettings(Settings.ACTION_DEVICE_INFO_SETTINGS));
    }

    private void openSystemSettings(String action) {
        try {
            Intent intent = new Intent(action);
            startActivity(intent);
        } catch (Exception e) {
            // Fallback to main settings
            Intent intent = new Intent(Settings.ACTION_SETTINGS);
            startActivity(intent);
        }
    }
}
