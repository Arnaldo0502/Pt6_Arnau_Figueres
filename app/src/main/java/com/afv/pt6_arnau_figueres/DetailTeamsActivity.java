package com.afv.pt6_arnau_figueres;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.afv.pt6_arnau_figueres.model.Team;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class DetailTeamsActivity extends AppCompatActivity {
    
    private RequestQueue queue = null;
    private final List<Team> elements = new ArrayList<>();
    private MyRecyclerViewAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String leagueName = getIntent().getStringExtra("LEAGUE_NAME");
        adapter = new MyRecyclerViewAdapter(elements, leagueName);

        TextView tvLeagueName = findViewById(R.id.tvLeagueName);
        RecyclerView viewLlista = findViewById(R.id.viewLlista);
        Button btnBack = findViewById(R.id.btnBackDetail);
        
        viewLlista.setLayoutManager(new LinearLayoutManager(this));
        viewLlista.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());
        
        if (leagueName != null) {
            tvLeagueName.setText("Liga " + leagueName);
            if (hiHaConnexio()) {
                String urlLliga = "https://www.vidalibarraquer.net/android/sports/" + leagueName.toLowerCase() + ".json";
                loadData(urlLliga);
            } else {
                Toast.makeText(this, "No hi ha connexió a internet", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void loadData(String URL){
        if (queue == null) {
            queue = Volley.newRequestQueue(this);
        }
        
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            elements.clear();
                            JSONArray jsonArray = response.getJSONArray("teams");
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject obj = jsonArray.getJSONObject(i);
                                Team t = new Team(
                                        obj.getInt("team_id"),
                                        obj.getString("team_name"),
                                        obj.getString("team_abbreviation")
                                );
                                elements.add(t);
                            }
                            adapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(DetailTeamsActivity.this, "Error: l'estructura del JSON no és l'esperada", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(DetailTeamsActivity.this, "Error de xarxa: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
        });
        queue.add(request);
    }

    private boolean hiHaConnexio() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            NetworkCapabilities capabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return capabilities != null && (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) || 
                   capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR));
        } else {
            NetworkInfo activeNetwork = connectivityManager.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnected();
        }
    }
}
