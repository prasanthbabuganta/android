package com.indriod.launcher;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Adapter for displaying apps in a grid layout
 */
public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {
    private Context mContext;
    private List<AppInfo> mApps;

    public AppAdapter(Context context, List<AppInfo> apps) {
        this.mContext = context;
        this.mApps = apps;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_app, parent, false);
        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        AppInfo app = mApps.get(position);
        holder.appIcon.setImageDrawable(app.icon);
        holder.appLabel.setText(app.label);

        // Launch app on click
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setClassName(app.packageName, app.className);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            mContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return mApps.size();
    }

    static class AppViewHolder extends RecyclerView.ViewHolder {
        ImageView appIcon;
        TextView appLabel;

        AppViewHolder(View itemView) {
            super(itemView);
            appIcon = itemView.findViewById(R.id.app_icon);
            appLabel = itemView.findViewById(R.id.app_label);
        }
    }
}
