package sportsleague;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name;
    private String phoneNumber;
    private List<Player> teamPlayers = new ArrayList<>();
    private List<String> coaches;
    private List<String> managers;

    public Team(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public boolean addPlayer(Player playerToAdd) {
        if (teamPlayers.size() == 20) {
            throw new TeamException("Team is full with 20 players.");
        }

        return teamPlayers.add(playerToAdd);
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public List<Player> getTeamPlayers() {
        return new ArrayList<>(teamPlayers);
    }

    public void setTeamPlayers(List<Player> teamPlayers) {
        this.teamPlayers = teamPlayers;
    }

    public List<String> getCoaches() {
        return coaches;
    }

    public List<String> getManagers() {
        return managers;
    }
}
