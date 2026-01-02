package com.afv.pt6_arnau_figueres;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        carrgarImg();
    }

    private void carrgarImg() {
        ImageView img1 = findViewById(R.id.img1);
        ImageView img2 = findViewById(R.id.img2);
        ImageView img3 = findViewById(R.id.img3);
        ImageView img4 = findViewById(R.id.img4);
        ImageView img5 = findViewById(R.id.img5);

        String url1 = "https://www.vidalibarraquer.net/android/sports/mlb.png";
        String url2 = "https://www.vidalibarraquer.net/android/sports/mls.png";
        String url3 = "https://www.vidalibarraquer.net/android/sports/nba.png";
        String url4 = "https://www.vidalibarraquer.net/android/sports/nfl.png";
        String url5 = "https://www.vidalibarraquer.net/android/sports/nhl.png";

        configureImage(img1, url1, "MLB");
        configureImage(img2, url2, "MLS");
        configureImage(img3, url3, "NBA");
        configureImage(img4, url4, "NFL");
        configureImage(img5, url5, "NHL");
    }

    private void configureImage(ImageView imageView, String url, String leagueName) {
        Glide.with(this)
                .load(url)
                .placeholder(R.drawable.ic_launcher_background) 
                .error(R.drawable.ic_launcher_foreground)       
                .into(imageView);

        imageView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailTeamsActivity.class);
            intent.putExtra("LEAGUE_NAME", leagueName);
            startActivity(intent);
        });
    }
}