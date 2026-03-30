package com.example.soccerteammanagement.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerteammanagement.R;
import com.example.soccerteammanagement.model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {
    private List<Player> playerList;

    public PlayerAdapter(List<Player> playerList) {
        this.playerList = new ArrayList<>(playerList);
    }

    // Update list and refresh UI
    public void updateData(List<Player> newList) {
        this.playerList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    // create view holder
    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    //bind data
    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = playerList.get(position);
        // Map data to views
        holder.tvPlayerName.setText(player.getName());
        holder.tvPlayerPosition.setText(player.getPosition());
        holder.tvPlayerNumber.setText(String.valueOf(player.getJerseyNumber()));
    }


    @Override
    public int getItemCount() { return playerList.size(); }

    // recycler view
    static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView tvPlayerName, tvPlayerPosition, tvPlayerNumber;
        public PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPlayerName = itemView.findViewById(R.id.tvPlayerName);
            tvPlayerPosition = itemView.findViewById(R.id.tvPlayerPosition);
            tvPlayerNumber = itemView.findViewById(R.id.tvPlayerNumber);
        }
    }
}
