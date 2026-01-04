package com.afv.pt6_arnau_figueres;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.afv.pt6_arnau_figueres.model.Team;

import java.util.List;

public class MyRecyclerViewAdapter extends RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder> {

    private List<Team> elements;
    private String leagueName;

    public MyRecyclerViewAdapter(List<Team> elements, String leagueName) {
        this.elements = elements;
        this.leagueName = leagueName;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View viewElement = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_holder, parent, false);
        return new ViewHolder(viewElement);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.getTxtElement().setText(elements.get(position).getName());
    }

    @Override
    public int getItemCount() {
        return elements.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView txtElement;

        public ViewHolder(View itemView) {
            super(itemView);
            // Quan fem click a la llista mostrem l'element
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ViewHolder.this.mostraElement(v);
                }
            });

            txtElement = itemView.findViewById(R.id.textElement);
        }

        private void mostraElement(View v) {
            Intent intent = new Intent(v.getContext(), DataTeamActivity.class);
            Team team = elements.get(getAdapterPosition());
            
            // Pasamos los datos disponibles en la clase Team
            intent.putExtra("id", team.getId());
            intent.putExtra("name", team.getName());
            intent.putExtra("abbreviation", team.getAbbreviation());
            intent.putExtra("LEAGUE_NAME", leagueName);
            
            v.getContext().startActivity(intent);
        }

        public TextView getTxtElement() {
            return txtElement;
        }
    }
}
