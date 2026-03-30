package com.example.soccerteammanagement.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerteammanagement.R;
import com.example.soccerteammanagement.model.Match;
import java.util.ArrayList;
import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {
    private List<Match> matchList;

    public MatchAdapter(List<Match> matchList) {
        this.matchList = new ArrayList<>(matchList);
    }

    public void updateData(List<Match> newList) {
        this.matchList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }
    // create view holder
    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }
    // bind data to view holder
    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        Match match = matchList.get(position);
        holder.tvTeams.setText(match.getName());
        holder.tvScore.setText(match.getScore());
        holder.tvDate.setText(match.getDate());
    }

    @Override
    public int getItemCount() { return matchList.size(); }

    // recycler view
    static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView tvTeams, tvScore, tvDate;
        public MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTeams = itemView.findViewById(R.id.tvTeams);
            tvScore = itemView.findViewById(R.id.tvScore);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
