package com.example.soccerteammanagement.repository;
import com.example.soccerteammanagement.model.Player;
import java.util.List;
public class PlayerRepository extends Repository<Player> {
    public PlayerRepository() {
        super();
    }

    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equals(team));
    }
}
