package com.example.soccerteammanagement.repository;
import com.example.soccerteammanagement.model.Team;
import java.util.List;
public class TeamRepository extends Repository<Team> {
    public TeamRepository() {
        super();
    }

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equals(league));
    }
}
