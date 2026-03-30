package com.example.soccerteammanagement.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerteammanagement.Adapter.TeamAdapter;
import com.example.soccerteammanagement.R;
import com.example.soccerteammanagement.data.DataProvider;
import com.example.soccerteammanagement.interfaces.SearchableFragment;
import com.example.soccerteammanagement.model.Team;
import com.example.soccerteammanagement.repository.TeamRepository;
import java.util.List;

public class TeamsFragment extends Fragment implements SearchableFragment {
    private TeamRepository teamRepo;
    private TeamAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        //use of generic repository classes
        teamRepo = DataProvider.getTeamRepo();
        RecyclerView rv = view.findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new TeamAdapter(teamRepo.getAll());
        rv.setAdapter(adapter);

        return view;
    }

    @Override
    public void onSearch(String query) {
        List<Team> result;
        if (query.isEmpty()) {
            result = teamRepo.getAll();
        } else {
            // Lambda filter by team name
            result = teamRepo.filter(t -> t.getName().toLowerCase().contains(query.toLowerCase()));
        }
        adapter.updateData(result);
    }
}
