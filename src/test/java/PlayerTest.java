import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import sportsleague.League;
import sportsleague.Player;
import sportsleague.LeaguePlayerException;
import sportsleague.Team;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {
    Player p1 = new Player("Name", "1234567890");
    League league = new League();

    @Test
    public void createNewPlayer(){
        assertEquals("Name", p1.getName());
        assertEquals("1234567890", p1.getPhoneNumber());
    }

    @Test
    public void addPlayerToLeague() {
        List<Player> expectedLeaguePlayers = new ArrayList<>();
        expectedLeaguePlayers.add(p1);

        assertTrue(league.addPlayer(p1));
    }

    @Test
    public void addPlayerToLeagueWTeam() {
        Team t1 = new Team();
        Player p2 = new Player("Name", "1234567890", t1);

        List<Player> expectedLeaguePlayers = new ArrayList<>();
        expectedLeaguePlayers.add(p1);

        assertEquals(t1, p2.getTeam());
        assertTrue(league.addPlayer(p1));
    }

    @Test
    public void addIncorrectPhoneNumber() {
        Player incorrectPhoneNumPlayer = new Player("Name", "31234567890");

        assertThrows(LeaguePlayerException.class, () -> league.addPlayer(incorrectPhoneNumPlayer));
    }

    @Test
    public void addSamePlayer() {
        league.addPlayer(p1);

        Player samePlayer = new Player("Name", "1234567890");

        assertThrows(LeaguePlayerException.class,() -> league.addPlayer(samePlayer));
    }

    @Test
    public void addMultiplePlayersToLeague() {
        List<Player> expectedLeaguePlayers = new ArrayList<>();
        Player p2 = new Player("Tom", "6468773908");
        Player p3 = new Player("Gabriela", "8847638974");
        Player p4 = new Player("Alice", "347894332");

        expectedLeaguePlayers.add(p1);
        expectedLeaguePlayers.add(p2);
        expectedLeaguePlayers.add(p3);

        league.addPlayer(p1);
        league.addPlayer(p2);
        league.addPlayer(p3);

        assertArrayEquals(expectedLeaguePlayers.toArray(), league.getAllLeaguePlayers().toArray());
    }

    @Test
    public void getDefaultLeaguePlayers() {
        List<Player> expectedLeaguePlayers = new ArrayList<>();

        assertArrayEquals(expectedLeaguePlayers.toArray(), league.getAllLeaguePlayers().toArray());
    }

    @Test
    public void getFreeAgentPlayerTeam() {
        assertNull(p1.getTeam());
    }

    @Test
    public void assignPlayerTeam() {
        Team t1 = new Team();

        p1.setTeam(t1);

        assertEquals(t1, p1.getTeam());
    }

    @Test
    @Disabled
    public void assignPlayerFullTeam() {

    }

    @Test
    @Disabled
    public void removePlayerFromTeam() {

    }
}