package com.example.soccerteammanagement.iterators;
import com.example.soccerteammanagement.model.Team;
import java.util.List;
import java.util.NoSuchElementException;

public class TeamIterator implements CustomIterator<Team>{
    List<Team> teams;
    int index = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }
    @Override
    public boolean hasNext() {
        return index < teams.size();
    }
    @Override
    public Team next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }
        Team team = teams.get(index);
        index++; // Move to the next team
        return team;
    }
}
