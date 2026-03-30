package com.example.soccerteammanagement.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerteammanagement.Adapter.PlayerAdapter;
import com.example.soccerteammanagement.R;
import com.example.soccerteammanagement.data.DataProvider;
import com.example.soccerteammanagement.interfaces.SearchableFragment;
import com.example.soccerteammanagement.model.Player;
import com.example.soccerteammanagement.repository.PlayerRepository;
import java.util.List;

public class PlayersFragment extends Fragment implements SearchableFragment {
    private PlayerRepository playerRepo;
    private PlayerAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        playerRepo = DataProvider.getPlayerRepo();
        RecyclerView rv = view.findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlayerAdapter(playerRepo.getAll());
        rv.setAdapter(adapter);

        return view;
    }

    @Override
    public void onSearch(String query) {
        List<Player> filtered;
        if (query.isEmpty()) {
            filtered = playerRepo.getAll();
        } else {
            // Lambda filter
            filtered = playerRepo.filter(p ->
                    p.getName().toLowerCase().contains(query.toLowerCase()));
        }
        adapter.updateData(filtered);
    }

    // Example of sorting using lambdas
    public void sortByNumber() {
        List<Player> sorted = playerRepo.sort((p1, p2) -> Integer.compare(p1.getJerseyNumber(), p2.getJerseyNumber()));
        adapter.updateData(sorted);
    }
}
