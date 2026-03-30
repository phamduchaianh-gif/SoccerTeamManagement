package com.example.soccerteammanagement.model;

import java.util.UUID;

public class Team implements SoccerEntity {
    private String id;
    private String name;
    private String country;
    private String league;
    private String stadium;
    private int foundedYear;

    public Team(String id, String name, String country, String league, String stadium, int foundedYear) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        this(UUID.randomUUID().toString(), name, country, league, stadium, foundedYear);
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return name; }

    public String getCountry() { return country; }
    public String getLeague() { return league; }
    public String getStadium() { return stadium; }
    public int getFoundedYear() { return foundedYear; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
}
