package com.afv.pt6_arnau_figueres;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvLeagueName = findViewById(R.id.tvLeagueName);

        String leagueName = getIntent().getStringExtra("LEAGUE_NAME");
        if (leagueName != null) {
            tvLeagueName.setText(leagueName);
        }
    }

    private void loadData(){}
}