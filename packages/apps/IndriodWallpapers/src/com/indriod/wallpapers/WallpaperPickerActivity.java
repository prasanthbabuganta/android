package com.indriod.wallpapers;

import android.app.Activity;
import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Wallpaper picker activity for Indriod OS
 * Allows users to select and set wallpapers from a built-in collection
 */
public class WallpaperPickerActivity extends Activity {
    private RecyclerView mWallpaperRecyclerView;
    private WallpaperAdapter mWallpaperAdapter;
    private List<WallpaperInfo> mWallpapers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallpaper_picker);

        mWallpaperRecyclerView = findViewById(R.id.wallpaper_recycler_view);

        // Setup grid layout with 2 columns
        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        mWallpaperRecyclerView.setLayoutManager(layoutManager);

        // Load wallpapers
        loadWallpapers();

        // Setup adapter with click listener
        mWallpaperAdapter = new WallpaperAdapter(this, mWallpapers, wallpaper -> {
            setWallpaper(wallpaper);
        });
        mWallpaperRecyclerView.setAdapter(mWallpaperAdapter);
    }

    /**
     * Load available wallpapers
     * In a real implementation, this would load from assets or external storage
     */
    private void loadWallpapers() {
        mWallpapers = new ArrayList<>();

        // Add default Android wallpapers as placeholders
        // In a real implementation, you would load custom Indriod wallpapers
        WallpaperInfo defaultWallpaper = new WallpaperInfo();
        defaultWallpaper.name = "Default";
        defaultWallpaper.resourceId = android.R.drawable.screen_background_dark;
        mWallpapers.add(defaultWallpaper);

        WallpaperInfo lightWallpaper = new WallpaperInfo();
        lightWallpaper.name = "Light";
        lightWallpaper.resourceId = android.R.drawable.screen_background_light;
        mWallpapers.add(lightWallpaper);

        // Add more wallpapers (these are placeholders using Android system resources)
        for (int i = 0; i < 6; i++) {
            WallpaperInfo wallpaper = new WallpaperInfo();
            wallpaper.name = "Wallpaper " + (i + 1);
            wallpaper.resourceId = android.R.drawable.screen_background_dark;
            mWallpapers.add(wallpaper);
        }
    }

    /**
     * Set the selected wallpaper
     */
    private void setWallpaper(WallpaperInfo wallpaper) {
        try {
            WallpaperManager wallpaperManager = WallpaperManager.getInstance(this);
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(), wallpaper.resourceId);

            if (bitmap != null) {
                wallpaperManager.setBitmap(bitmap);
                Toast.makeText(this, "Wallpaper set successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to load wallpaper", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            Toast.makeText(this, "Failed to set wallpaper: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
