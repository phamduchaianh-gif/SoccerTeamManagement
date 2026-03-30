package com.example.soccerteammanagement.data;

import com.example.soccerteammanagement.model.Match;
import com.example.soccerteammanagement.model.Player;
import com.example.soccerteammanagement.model.SoccerEntity;
import com.example.soccerteammanagement.model.Team;
import com.example.soccerteammanagement.repository.MatchRepository;
import com.example.soccerteammanagement.repository.PlayerRepository;
import com.example.soccerteammanagement.repository.Repository;
import com.example.soccerteammanagement.repository.TeamRepository;
import java.util.ArrayList;
import java.util.List;

public class DataProvider<T extends SoccerEntity> {

    private static final TeamRepository teamRepo = new TeamRepository();
    private static final PlayerRepository playerRepo = new PlayerRepository();
    private static final MatchRepository matchRepo = new MatchRepository();

    public static TeamRepository getTeamRepo() {
        return teamRepo;
    }

    public static PlayerRepository getPlayerRepo() {
        return playerRepo;
    }

    public static MatchRepository getMatchRepo() {
        return matchRepo;
    }
    
    public List<T> getSampleData(Class<T> type) {
        List<T> data = new ArrayList<>();
        if (type.equals(Team.class)) {
            data.add((T) new Team("FC Barcelona", "Spain", "La Liga", "Camp Nou", 1899));
            data.add((T) new Team("Manchester United", "England", "Premier League", "Old Trafford", 1878));
            data.add((T) new Team("Bayern Munich", "Germany", "Bundesliga", "Allianz Arena", 1900));
            data.add((T) new Team("Juventus", "Italy", "Serie A", "Allianz Stadium", 1897));
            data.add((T) new Team("Paris Saint-Germain", "France", "Ligue 1", "Parc des Princes", 1970));
            data.add((T) new Team("Ajax Amsterdam", "Netherlands", "Eredivisie", "Johan Cruyff Arena", 1900));
            data.add((T) new Team("River Plate", "Argentina", "Primera División", "El Monumental", 1901));
            data.add((T) new Team("Flamengo", "Brazil", "Brasileirão", "Maracanã", 1895));
        } else if (type.equals(Player.class)) {
            data.add((T) new Player("Lionel Messi", 34, "Argentina", "Forward", "FC Barcelona", 10));
            data.add((T) new Player("Cristiano Ronaldo", 36, "Portugal", "Forward", "Juventus", 7));
            data.add((T) new Player("Robert Lewandowski", 32, "Poland", "Forward", "Bayern Munich", 9));
            data.add((T) new Player("Kevin De Bruyne", 29, "Belgium", "Midfielder", "Manchester City", 17));
            data.add((T) new Player("Virgil van Dijk", 30, "Netherlands", "Defender", "Liverpool", 4));
            data.add((T) new Player("Manuel Neuer", 35, "Germany", "Goalkeeper", "Bayern Munich", 1));
            data.add((T) new Player("Kylian Mbappé", 22, "France", "Forward", "Paris Saint-Germain", 7));
            data.add((T) new Player("Erling Haaland", 20, "Norway", "Forward", "Borussia Dortmund", 9));
            data.add((T) new Player("Bruno Fernandes", 26, "Portugal", "Midfielder", "Manchester United", 18));
            data.add((T) new Player("Joshua Kimmich", 26, "Germany", "Midfielder", "Bayern Munich", 6));
            data.add((T) new Player("Jan Oblak", 28, "Slovenia", "Goalkeeper", "Atletico Madrid", 13));
            data.add((T) new Player("Neymar Jr.", 29, "Brazil", "Forward", "Paris Saint-Germain", 10));
        } else if (type.equals(Match.class)) {
            data.add((T) new Match("FC Barcelona", "Real Madrid", "2-1", "La Liga", "2023-04-10", "Camp Nou"));
            data.add((T) new Match("Manchester United", "Liverpool", "0-3", "Premier League", "2023-03-15", "Old Trafford"));
            data.add((T) new Match("Bayern Munich", "Borussia Dortmund", "4-2", "Bundesliga", "2023-04-01", "Allianz Arena"));
            data.add((T) new Match("Juventus", "AC Milan", "1-1", "Serie A", "2023-03-20", "Allianz Stadium"));
            data.add((T) new Match("Paris Saint-Germain", "Lyon", "3-0", "Ligue 1", "2023-04-05", "Parc des Princes"));
            data.add((T) new Match("FC Barcelona", "Bayern Munich", "0-3", "Champions League", "2023-02-28", "Camp Nou"));
            data.add((T) new Match("Manchester City", "Paris Saint-Germain", "2-1", "Champions League", "2023-03-08", "Etihad Stadium"));
            data.add((T) new Match("Liverpool", "Ajax Amsterdam", "1-0", "Champions League", "2023-03-01", "Anfield"));
        }
        return data;
    }

    public void populateRepository(Repository<T> repository, Class<T> type) {
        List<T> samples = getSampleData(type);
        for (T item : samples) {
            repository.add(item);
        }
    }
}
