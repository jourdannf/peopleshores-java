package sportsleague;

import java.util.ArrayList;
import java.util.List;

public class League {
    List<Player> leaguePlayers = new ArrayList<>();
    List<Team> teams = new ArrayList<>();

    public League() {

    }

    public boolean addPlayer(Player playerToAdd) {
        if (!playerToAdd.getPhoneNumber().matches("\\d{10}")) {
            throw new LeaguePlayerException("Player: " + playerToAdd.getName() + " has incorrect format for phone number: " + playerToAdd.getPhoneNumber());
        }

        if(leaguePlayers.contains(playerToAdd)) {
            throw new LeaguePlayerException("Player: " + playerToAdd.getName() + " with phone number " + playerToAdd.getPhoneNumber() + " is already a player in your league");
        }

        return leaguePlayers.add(playerToAdd);
    }

    public boolean addTeam(Team teamToAdd) {
        return teams.add(teamToAdd);
    }

    public List<Player> getAllLeaguePlayers(){
        return leaguePlayers;
    }
}
