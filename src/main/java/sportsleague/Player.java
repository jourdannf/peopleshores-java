package sportsleague;

import java.util.Objects;

public class Player {
    private String name;
    private String phoneNumber;
    private Team team;

    public Player(String name, String phoneNumber, Team team) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.team = team;
    }

    public Player(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team assignedTeam) {
        team = assignedTeam;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name) && Objects.equals(phoneNumber, player.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, phoneNumber);
    }
}
