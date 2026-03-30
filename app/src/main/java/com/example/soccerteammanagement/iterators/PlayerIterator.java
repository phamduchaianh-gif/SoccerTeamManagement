package com.example.soccerteammanagement.iterators;
import com.example.soccerteammanagement.model.Player;
import java.util.List;
import java.util.NoSuchElementException;

public class PlayerIterator implements CustomIterator<Player>{
    private List<Player> players;
    private int index = 0;

    public PlayerIterator(List<Player> players) {
        this.players = players;
    }
    @Override
    public boolean hasNext() {
        return index < players.size();
    }
    @Override
    public Player next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }
        return players.get(index++);
    }
}
