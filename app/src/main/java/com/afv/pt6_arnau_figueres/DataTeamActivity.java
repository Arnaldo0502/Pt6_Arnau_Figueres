package com.afv.pt6_arnau_figueres;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DataTeamActivity extends AppCompatActivity {
    private RequestQueue queue = null;
    private TextView tvTitles;
    private TextView tvTeamStadium;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_data_team);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnBack = findViewById(R.id.btnBackData);
        btnBack.setOnClickListener(v -> finish());

        // Referenciem els TextViews
        TextView tvName = findViewById(R.id.tvTeamName);
        TextView tvAbbr = findViewById(R.id.tvTeamAbbreviation);
        tvTitles = findViewById(R.id.tvTitles);
        tvTeamStadium = findViewById(R.id.tvTeam_stadium);
        ImageView imgEscudo = findViewById(R.id.imgEscudo);

        // Recollim les dades de l'intent
        String leagueName = getIntent().getStringExtra("LEAGUE_NAME");
        String name = getIntent().getStringExtra("name");
        String abbreviation = getIntent().getStringExtra("abbreviation");

        if (name != null) tvName.setText(name);
        if (abbreviation != null) tvAbbr.setText(abbreviation);

        if (leagueName != null && abbreviation != null) {
            if (NetworkUtils.hiHaConnexio(this)) {
                String leagueLower = leagueName.toLowerCase();
                String abbrLower = abbreviation.toLowerCase();

                SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
                String baseUrl = prefs.getString("url_json", "https://www.vidalibarraquer.net/android/sports/");

                // Configurar URL del JSON i carregar dades
                String urlJson = baseUrl + leagueLower + "/" + abbrLower + ".json";
                loadData(urlJson);

                // Configurar URL de la imatge i carregar-la
                String urlPNG = baseUrl + leagueLower + "/" + abbrLower + ".png";
                configureImage(imgEscudo, urlPNG);
            } else {
                Toast.makeText(this, "No hi ha connexió a internet", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Falten dades de la lliga o de l'equip", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadData(String URL) {
        if (queue == null) {
            queue = Volley.newRequestQueue(this);
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            JSONArray dataArray = response.getJSONArray("data");
                            if (dataArray.length() > 0) {
                                JSONObject obj = dataArray.getJSONObject(0);
                                String titles = obj.getString("titles");
                                String stadium = obj.getString("team_stadium");

                                tvTitles.setText("Tituls totals: " + titles);
                                tvTeamStadium.setText("Estadi de l'equip: " + stadium);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(DataTeamActivity.this, "Error en processar JSON", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(DataTeamActivity.this, "Error de xarxa: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
        queue.add(request);
    }

    private void configureImage(ImageView imageView, String url) {
        Glide.with(this)
                .load(url)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_foreground)
                .into(imageView);
    }
}
