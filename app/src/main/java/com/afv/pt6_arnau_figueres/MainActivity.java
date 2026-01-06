package com.afv.pt6_arnau_figueres;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;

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

    @Override
    protected void onResume() {
        super.onResume();
        carrgarImg();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            Intent intent = new Intent(this, ConfiguracioActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void carrgarImg() {
        ImageView img1 = findViewById(R.id.img1);
        ImageView img2 = findViewById(R.id.img2);
        ImageView img3 = findViewById(R.id.img3);
        ImageView img4 = findViewById(R.id.img4);
        ImageView img5 = findViewById(R.id.img5);

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String baseUrl = prefs.getString("url_json","");
        TextView tvUrlActual = findViewById(R.id.tvUrlActual);
        tvUrlActual.setText("URL Base\n" + baseUrl);


        String url1 = baseUrl + "mlb.png";
        String url2 = baseUrl + "mls.png";
        String url3 = baseUrl + "nba.png";
        String url4 = baseUrl + "nfl.png";
        String url5 = baseUrl + "nhl.png";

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
