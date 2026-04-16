package com.example.istreamapp.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.istreamapp.R;
import com.example.istreamapp.database.AppDatabase;
import com.example.istreamapp.database.PlaylistItem;
import com.example.istreamapp.utils.SessionManager;
import com.example.istreamapp.utils.YoutubeUtils;

public class HomeActivity extends AppCompatActivity {

    private EditText etVideoUrl;
    private WebView webView;
    private AppDatabase db;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (SessionManager.getUserId(this) == -1) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_home);

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "istream_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        etVideoUrl = findViewById(R.id.etVideoUrl);
        webView = findViewById(R.id.webView);

        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnAddPlaylist = findViewById(R.id.btnAddPlaylist);
        Button btnMyPlaylist = findViewById(R.id.btnMyPlaylist);
        Button btnLogout = findViewById(R.id.btnLogout);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);

        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient());

        String incomingUrl = getIntent().getStringExtra("video_url");
        if (incomingUrl != null && !incomingUrl.isEmpty()) {
            etVideoUrl.setText(incomingUrl);
            playVideo(incomingUrl);
        }

        btnPlay.setOnClickListener(v -> {
            String url = etVideoUrl.getText().toString().trim();
            playVideo(url);
        });

        btnAddPlaylist.setOnClickListener(v -> {
            String url = etVideoUrl.getText().toString().trim();
            String videoId = YoutubeUtils.extractVideoId(url);

            if (videoId == null) {
                Toast.makeText(this, "Invalid YouTube URL", Toast.LENGTH_SHORT).show();
                return;
            }

            PlaylistItem item = new PlaylistItem();
            item.userId = SessionManager.getUserId(this);
            item.videoUrl = url;

            db.playlistDao().insertPlaylistItem(item);
            Toast.makeText(this, "Added to playlist", Toast.LENGTH_SHORT).show();
        });

        btnMyPlaylist.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, PlaylistActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            SessionManager.logout(this);
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void playVideo(String url) {
        if (url.isEmpty()) {
            Toast.makeText(this, "Enter YouTube URL", Toast.LENGTH_SHORT).show();
            return;
        }

        String videoId = YoutubeUtils.extractVideoId(url);

        if (videoId == null) {
            Toast.makeText(this, "Invalid YouTube URL", Toast.LENGTH_SHORT).show();
            return;
        }

        String html = "<html><body style='margin:0;padding:0;'>" +
                "<iframe width='100%' height='100%' " +
                "src='https://www.youtube.com/embed/" + videoId + "?playsinline=1' " +
                "frameborder='0' " +
                "allow='accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture' " +
                "allowfullscreen></iframe>" +
                "</body></html>";

        webView.loadDataWithBaseURL(
                "https://www.youtube.com",
                html,
                "text/html",
                "utf-8",
                null
        );
    }
}