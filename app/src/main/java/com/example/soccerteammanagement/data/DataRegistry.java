package com.example.soccerteammanagement.data;

import com.example.soccerteammanagement.model.Match;
import com.example.soccerteammanagement.model.Player;
import com.example.soccerteammanagement.model.Team;
public class DataRegistry {
    private static final DataProvider<Team> teamProvider = new DataProvider<>();
    private static final DataProvider<Player> playerProvider = new DataProvider<>();
    private static final DataProvider<Match> matchProvider = new DataProvider<>();

    public static void init() {
        teamProvider.populateRepository(DataProvider.getTeamRepo(), Team.class);
        playerProvider.populateRepository(DataProvider.getPlayerRepo(), Player.class);
        matchProvider.populateRepository(DataProvider.getMatchRepo(), Match.class);
    }
}
