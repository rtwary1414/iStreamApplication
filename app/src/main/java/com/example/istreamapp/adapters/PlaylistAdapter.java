package com.example.istreamapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.istreamapp.R;
import com.example.istreamapp.database.PlaylistItem;

import java.util.List;

public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(PlaylistItem item);
    }

    private final List<PlaylistItem> playlist;
    private final OnItemClickListener listener;

    public PlaylistAdapter(List<PlaylistItem> playlist, OnItemClickListener listener) {
        this.playlist = playlist;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_playlist, parent, false);
        return new PlaylistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {
        PlaylistItem item = playlist.get(position);
        holder.tvPlaylistUrl.setText(item.videoUrl);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return playlist.size();
    }

    static class PlaylistViewHolder extends RecyclerView.ViewHolder {
        TextView tvPlaylistUrl;

        public PlaylistViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPlaylistUrl = itemView.findViewById(R.id.tvPlaylistUrl);
        }
    }
}