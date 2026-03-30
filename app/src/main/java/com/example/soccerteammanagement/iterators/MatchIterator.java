package com.example.soccerteammanagement.iterators;
import com.example.soccerteammanagement.model.Match;
import java.util.List;
import java.util.NoSuchElementException;

public class MatchIterator implements CustomIterator<Match>{
    private List<Match> matches;
    private int index = 0;

    public MatchIterator(List<Match> matches) {
        this.matches = matches;
    }
    @Override
    public boolean hasNext() {
        return index < matches.size();
    }
    @Override
    public Match next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }
        return matches.get(index++);
    }
}
