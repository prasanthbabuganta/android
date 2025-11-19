package com.indriod.wallpapers;

import android.app.Activity;
import android.app.WallpaperManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private RecyclerView recyclerView;
    private WallpaperAdapter adapter;
    private WallpaperManager wallpaperManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wallpaperManager = WallpaperManager.getInstance(this);

        recyclerView = findViewById(R.id.wallpaper_grid);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        loadWallpapers();
    }

    private void loadWallpapers() {
        List<WallpaperInfo> wallpapers = new ArrayList<>();

        // Add built-in wallpapers (using Android system drawables as placeholders)
        wallpapers.add(new WallpaperInfo("Mountain", android.R.drawable.screen_background_dark));
        wallpapers.add(new WallpaperInfo("Ocean", android.R.drawable.screen_background_light));
        wallpapers.add(new WallpaperInfo("Forest", android.R.drawable.screen_background_dark_transparent));
        wallpapers.add(new WallpaperInfo("Desert", android.R.drawable.screen_background_light_transparent));
        wallpapers.add(new WallpaperInfo("City", android.R.drawable.dialog_frame));
        wallpapers.add(new WallpaperInfo("Space", android.R.drawable.dark_header));

        adapter = new WallpaperAdapter(this, wallpapers, this::setWallpaper);
        recyclerView.setAdapter(adapter);
    }

    private void setWallpaper(WallpaperInfo info) {
        try {
            Drawable drawable = getResources().getDrawable(info.resourceId, null);
            wallpaperManager.setResource(info.resourceId);
            Toast.makeText(this, "Wallpaper set to " + info.name, Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Failed to set wallpaper", Toast.LENGTH_SHORT).show();
        }
    }
}
