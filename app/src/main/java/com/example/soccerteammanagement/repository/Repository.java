package com.example.soccerteammanagement.repository;
import com.example.soccerteammanagement.model.SoccerEntity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class Repository<T extends SoccerEntity>{
    protected final List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    };

    public List<T> getAll() {
        return items;
    }

    public void add(T item) {
        if (item != null){
            items.add(item);
        } else {
            throw new IllegalArgumentException("Item cannot be null.");
        }
    }

    // Requirement: Filter using lambda and streams
    public List<T> filter(Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    // Requirement: Sort using Comparator and lambda
    public List<T> sort(Comparator<T> comparator) {
        return items.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }
}
