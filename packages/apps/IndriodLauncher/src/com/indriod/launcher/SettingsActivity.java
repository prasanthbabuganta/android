package com.indriod.launcher;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/**
 * Settings activity for Indriod Launcher
 * Provides options to customize the launcher
 */
public class SettingsActivity extends Activity {
    private Button mWallpaperButton;
    private Button mAboutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        mWallpaperButton = findViewById(R.id.wallpaper_button);
        mAboutButton = findViewById(R.id.about_button);

        // Wallpaper button - opens wallpaper picker
        mWallpaperButton.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_SET_WALLPAPER);
                startActivity(Intent.createChooser(intent, getString(R.string.wallpaper_title)));
            } catch (android.content.ActivityNotFoundException e) {
                // Fallback to system wallpaper chooser
                Intent intent = new Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER);
                startActivity(intent);
            }
        });

        // About button - shows about dialog
        mAboutButton.setOnClickListener(v -> {
            // Open Indriod Settings app if available
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(
                    "com.indriod.settings",
                    "com.indriod.settings.IndriodSettingsActivity"
                ));
                startActivity(intent);
            } catch (Exception e) {
                // Fallback to Android settings
                Intent intent = new Intent(android.provider.Settings.ACTION_SETTINGS);
                startActivity(intent);
            }
        });
    }
}
