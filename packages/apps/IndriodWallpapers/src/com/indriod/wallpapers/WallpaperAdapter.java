package com.indriod.wallpapers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class WallpaperAdapter extends RecyclerView.Adapter<WallpaperAdapter.ViewHolder> {
    private Context context;
    private List<WallpaperInfo> wallpapers;
    private OnWallpaperClickListener listener;

    public interface OnWallpaperClickListener {
        void onWallpaperClick(WallpaperInfo wallpaper);
    }

    public WallpaperAdapter(Context context, List<WallpaperInfo> wallpapers, OnWallpaperClickListener listener) {
        this.context = context;
        this.wallpapers = wallpapers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_wallpaper, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        WallpaperInfo wallpaper = wallpapers.get(position);
        holder.wallpaperName.setText(wallpaper.name);
        holder.wallpaperImage.setImageResource(wallpaper.resourceId);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onWallpaperClick(wallpaper);
            }
        });
    }

    @Override
    public int getItemCount() {
        return wallpapers.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView wallpaperImage;
        TextView wallpaperName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            wallpaperImage = itemView.findViewById(R.id.wallpaper_image);
            wallpaperName = itemView.findViewById(R.id.wallpaper_name);
        }
    }
}
