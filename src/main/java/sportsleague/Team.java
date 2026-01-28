package sportsleague;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name;
    private String phoneNumber;
    private List<Player> teamPlayers = new ArrayList<>();
    private List<String> coaches = new ArrayList<>();
    private List<String> managers = new ArrayList<>();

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

    public boolean addCoach(String coachToAdd) {
        if (coaches.size() == 3) {
            throw new TeamException("Team is full with 3 coaches.");
        }
        return coaches.add(coachToAdd);
    }

    public boolean addManager(String managerToAdd) {
        if (managers.size() == 2) {
            throw new TeamException("Team is full with 2 managers.");
        }
        return managers.add(managerToAdd);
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
        return new ArrayList<>(coaches);
    }

    public List<String> getManagers() {
        return managers;
    }
}
