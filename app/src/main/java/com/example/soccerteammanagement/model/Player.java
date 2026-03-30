package com.example.soccerteammanagement.model;

import java.util.UUID;

public class Player implements SoccerEntity {
    private String id;
    private String name;
    private int age;
    private String country;
    private String position;
    private String team;
    private int jerseyNumber;

    public Player(String id, String name, int age, String country, String position, String team, int jerseyNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.country = country;
        this.position = position;
        this.team = team;
        this.jerseyNumber = jerseyNumber;
    }

    public Player(String name, int age, String country, String position, String team, int jerseyNumber) {
        this(UUID.randomUUID().toString(), name, age, country, position, team, jerseyNumber);
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return name; }

    public int getAge() { return age; }
    public String getCountry() { return country; }
    public String getPosition() { return position; }
    public String getTeam() { return team; }
    public int getJerseyNumber() { return jerseyNumber; }

    public void setTeam(String team) { this.team = team; }
    public void setPosition(String position) { this.position = position; }
    public void setJerseyNumber(int jerseyNumber) { this.jerseyNumber = jerseyNumber; }
}
