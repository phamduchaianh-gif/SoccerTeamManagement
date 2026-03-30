package com.example.soccerteammanagement.model;

import java.util.UUID;

public class Match implements SoccerEntity {
    private String id;
    private String homeTeam;
    private String awayTeam;
    private String score;
    private String league;
    private String date;
    private String stadium;

    public Match(String id, String homeTeam, String awayTeam, String score, String league, String date, String stadium) {
        this.id = id;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
        this.league = league;
        this.date = date;
        this.stadium = stadium;
    }

    public Match(String homeTeam, String awayTeam, String score, String league, String date, String stadium) {
        this(UUID.randomUUID().toString(), homeTeam, awayTeam, score, league, date, stadium);
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return homeTeam + " vs " + awayTeam; }

    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getScore() { return score; }
    public String getLeague() { return league; }
    public String getDate() { return date; }
    public String getStadium() { return stadium; }
}
