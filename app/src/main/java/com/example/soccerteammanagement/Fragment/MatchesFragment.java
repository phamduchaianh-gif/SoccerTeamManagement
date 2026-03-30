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
import com.example.soccerteammanagement.Adapter.MatchAdapter;
import com.example.soccerteammanagement.R;
import com.example.soccerteammanagement.data.DataProvider;
import com.example.soccerteammanagement.interfaces.SearchableFragment;
import com.example.soccerteammanagement.model.Match;
import com.example.soccerteammanagement.repository.MatchRepository;
import java.util.List;

public class MatchesFragment extends Fragment implements SearchableFragment {
    private MatchRepository matchRepo;
    private MatchAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        //Use generic repository from DataProvider
        matchRepo = DataProvider.getMatchRepo();
        RecyclerView rv = view.findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new MatchAdapter(matchRepo.getAll());
        rv.setAdapter(adapter);

        return view;
    }

    @Override
    public void onSearch(String query) {
        List<Match> filtered;
        if (query.isEmpty()) {
            filtered = matchRepo.getAll();
        } else {
            //Lambda filter
            filtered = matchRepo.filter(m ->
                    m.getName().toLowerCase().contains(query.toLowerCase()));
        }
        adapter.updateData(filtered);
    }
    
    public void sortByDate() {
        //Sort using Comparator with lambda
        List<Match> sorted = matchRepo.sort((m1, m2) -> m1.getDate().compareTo(m2.getDate()));
        adapter.updateData(sorted);
    }
}
