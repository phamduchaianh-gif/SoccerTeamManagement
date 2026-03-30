package com.example.soccerteammanagement.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerteammanagement.R;
import com.example.soccerteammanagement.model.Team;
import java.util.ArrayList;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {
    private List<Team> teamList;

    public TeamAdapter(List<Team> teamList) {
        this.teamList = new ArrayList<>(teamList);
    }

    public void updateData(List<Team> newList) {
        this.teamList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    // create view holder
    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = teamList.get(position);
        holder.tvTeamName.setText(team.getName());
        holder.tvLeague.setText(team.getLeague());
        holder.tvStadium.setText(team.getStadium());
    }

    @Override
    public int getItemCount() { return teamList.size(); }

    // recycler view
    public static class TeamViewHolder extends RecyclerView.ViewHolder {
        public final TextView tvTeamName;
        public final TextView tvLeague;
        public final TextView tvStadium;

        public TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTeamName = itemView.findViewById(R.id.tvTeamName);
            tvLeague = itemView.findViewById(R.id.tvLeague);
            tvStadium = itemView.findViewById(R.id.tvStadium);
        }
    }
}
