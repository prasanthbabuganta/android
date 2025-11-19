package com.indriod.launcher;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Main launcher activity for Indriod OS
 * Displays all installed applications in a grid layout with search capability
 */
public class LauncherActivity extends Activity {
    private RecyclerView mAppsRecyclerView;
    private AppAdapter mAppAdapter;
    private EditText mSearchBar;
    private ImageButton mSettingsButton;
    private List<AppInfo> mAllApps;
    private List<AppInfo> mFilteredApps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launcher);

        // Set wallpaper as background
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(this);
        View rootView = findViewById(R.id.launcher_root);
        rootView.setBackground(wallpaperManager.getDrawable());

        // Initialize views
        mAppsRecyclerView = findViewById(R.id.apps_recycler_view);
        mSearchBar = findViewById(R.id.search_bar);
        mSettingsButton = findViewById(R.id.settings_button);

        // Setup RecyclerView with grid layout (4 columns)
        GridLayoutManager layoutManager = new GridLayoutManager(this, 4);
        mAppsRecyclerView.setLayoutManager(layoutManager);

        // Load all apps
        loadApps();

        // Setup adapter
        mFilteredApps = new ArrayList<>(mAllApps);
        mAppAdapter = new AppAdapter(this, mFilteredApps);
        mAppsRecyclerView.setAdapter(mAppAdapter);

        // Setup search functionality
        mSearchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterApps(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Settings button click listener
        mSettingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(LauncherActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Load all installed applications
     */
    private void loadApps() {
        PackageManager packageManager = getPackageManager();
        Intent intent = new Intent(Intent.ACTION_MAIN, null);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        List<ResolveInfo> apps = packageManager.queryIntentActivities(intent, 0);
        mAllApps = new ArrayList<>();

        for (ResolveInfo app : apps) {
            AppInfo appInfo = new AppInfo();
            appInfo.label = app.loadLabel(packageManager).toString();
            appInfo.packageName = app.activityInfo.packageName;
            appInfo.className = app.activityInfo.name;
            appInfo.icon = app.loadIcon(packageManager);
            mAllApps.add(appInfo);
        }

        // Sort apps alphabetically
        Collections.sort(mAllApps, (a1, a2) ->
            a1.label.compareToIgnoreCase(a2.label));
    }

    /**
     * Filter apps based on search query
     */
    private void filterApps(String query) {
        mFilteredApps.clear();

        if (query.isEmpty()) {
            mFilteredApps.addAll(mAllApps);
        } else {
            String lowerQuery = query.toLowerCase();
            for (AppInfo app : mAllApps) {
                if (app.label.toLowerCase().contains(lowerQuery)) {
                    mFilteredApps.add(app);
                }
            }
        }

        mAppAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload apps in case any were installed/uninstalled
        loadApps();
        filterApps(mSearchBar.getText().toString());
    }

    @Override
    public void onBackPressed() {
        // Pressing back on launcher should go to home screen (do nothing)
        // Don't call super.onBackPressed()
    }
}
