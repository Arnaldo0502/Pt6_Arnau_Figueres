package com.afv.pt6_arnau_figueres;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.afv.pt6_arnau_figueres.model.Team;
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
    private final List<Team> teams = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        MyRecyclerViewAdapter adapter = new MyRecyclerViewAdapter(teams);

        TextView tvLeagueName = findViewById(R.id.tvLeagueName);
        String leagueName = getIntent().getStringExtra("LEAGUE_NAME");
        if (leagueName != null) {
            tvLeagueName.setText("Liga " + leagueName);
        }
        RecyclerView viewLlista = findViewById(R.id.viewLlista);
        viewLlista.setAdapter(adapter);

        if (!hiHaConnexio()){
            Toast.makeText(this, "No hi ha connexió a internet", Toast.LENGTH_SHORT).show();
        }
        String urlLliga = "https://www.vidalibarraquer.net/android/sports/mlb.json";
        loadData(viewLlista,urlLliga);



    }

    private void loadData(RecyclerView viewllLlista, String URL){
        if (queue == null) {
            queue = Volley.newRequestQueue(this);
        }
        JsonObjectRequest request = new JsonObjectRequest(URL,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // S'esborra la llista
                            teams.clear();
                            // Obtenim l'array
                            JSONArray jsonArray = response.getJSONArray("data");
                            // Recorrem l'array i afegim els elements a la llista
                            for (int i = 0; i < jsonArray.length(); i++) {
                                Team t = new Team(
                                        jsonArray.getJSONObject(i).getInt("id"),
                                        jsonArray.getJSONObject(i).getString("name"),
                                        jsonArray.getJSONObject(i).getString("abbreviation").toLowerCase()
                                );
                                teams.add(t);
                            }
                            viewllLlista.getAdapter().notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(DetailTeamsActivity.this, "Error en obtenir dades", Toast.LENGTH_SHORT).show();
                    }
        });
        queue.add(request);
    }

    private boolean hiHaConnexio() {
        boolean resultat = false;

        ConnectivityManager connectivityManager = (ConnectivityManager)
                getSystemService(Context.CONNECTIVITY_SERVICE);
        // Comprovem la versió del dispositiu Android
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            NetworkCapabilities capabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (capabilities != null) {
                if (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN)) {
                    resultat = true;
                }
            }
        } else { //versions anteriors d'Android
            NetworkInfo activeNetwork = connectivityManager.getActiveNetworkInfo();
            if (activeNetwork != null && activeNetwork.isConnectedOrConnecting()) {
                resultat = true;
            } else {
                resultat = false;
            }
        }

        return resultat;
    }
}