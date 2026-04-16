package com.example.istreamapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.istreamapp.R;
import com.example.istreamapp.adapters.PlaylistAdapter;
import com.example.istreamapp.database.AppDatabase;
import com.example.istreamapp.database.PlaylistItem;
import com.example.istreamapp.utils.SessionManager;

import java.util.List;

public class PlaylistActivity extends AppCompatActivity {

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playlist);

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "istream_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        Button btnPlaylistBack = findViewById(R.id.btnPlaylistBack);
        Button btnPlaylistLogout = findViewById(R.id.btnPlaylistLogout);
        RecyclerView playlistRecyclerView = findViewById(R.id.playlistRecyclerView);

        playlistRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        int userId = SessionManager.getUserId(this);
        List<PlaylistItem> playlist = db.playlistDao().getPlaylistByUserId(userId);

        PlaylistAdapter adapter = new PlaylistAdapter(playlist, item -> {
            Intent intent = new Intent(PlaylistActivity.this, HomeActivity.class);
            intent.putExtra("video_url", item.videoUrl);
            startActivity(intent);
            finish();
        });

        playlistRecyclerView.setAdapter(adapter);

        btnPlaylistBack.setOnClickListener(v -> finish());

        btnPlaylistLogout.setOnClickListener(v -> {
            SessionManager.logout(PlaylistActivity.this);
            Intent intent = new Intent(PlaylistActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}