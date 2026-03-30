package com.example.soccerteammanagement.repository;
import com.example.soccerteammanagement.model.Match;
import java.util.List;

public class MatchRepository extends Repository<Match> {
    public MatchRepository() {
        super();
    }

    public List<Match> filterByTeam(String teamName) {
        return filter(match ->
                match.getName().toLowerCase().contains(teamName.toLowerCase())
        );
    }
}
