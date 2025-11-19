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

/**
 * Adapter for displaying wallpapers in a grid layout
 */
public class WallpaperAdapter extends RecyclerView.Adapter<WallpaperAdapter.WallpaperViewHolder> {
    private Context mContext;
    private List<WallpaperInfo> mWallpapers;
    private OnWallpaperClickListener mListener;

    public interface OnWallpaperClickListener {
        void onWallpaperClick(WallpaperInfo wallpaper);
    }

    public WallpaperAdapter(Context context, List<WallpaperInfo> wallpapers, OnWallpaperClickListener listener) {
        this.mContext = context;
        this.mWallpapers = wallpapers;
        this.mListener = listener;
    }

    @NonNull
    @Override
    public WallpaperViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_wallpaper, parent, false);
        return new WallpaperViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WallpaperViewHolder holder, int position) {
        WallpaperInfo wallpaper = mWallpapers.get(position);
        holder.wallpaperImage.setImageResource(wallpaper.resourceId);
        holder.wallpaperName.setText(wallpaper.name);

        holder.itemView.setOnClickListener(v -> {
            if (mListener != null) {
                mListener.onWallpaperClick(wallpaper);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mWallpapers.size();
    }

    static class WallpaperViewHolder extends RecyclerView.ViewHolder {
        ImageView wallpaperImage;
        TextView wallpaperName;

        WallpaperViewHolder(View itemView) {
            super(itemView);
            wallpaperImage = itemView.findViewById(R.id.wallpaper_image);
            wallpaperName = itemView.findViewById(R.id.wallpaper_name);
        }
    }
}
