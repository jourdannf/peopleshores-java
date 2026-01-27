import org.junit.jupiter.api.Test;
import sportsleague.League;
import sportsleague.Player;
import sportsleague.Team;
import sportsleague.TeamException;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TeamTest {
    Team t1 = new Team("Name", "123456789");
    League league = new League();

    @Test
    public void createTeam() {
        assertEquals("Name", t1.getName());
        assertEquals("123456789", t1.getPhoneNumber());
        assertNull(t1.getTeamPlayers());
        assertNull(t1.getCoaches());
        assertNull(t1.getManagers());
    }

    @Test
    public void addTeamToLeague() {
        assertTrue(league.addTeam(t1));
    }

    @Test
    public void addTeamWithNoPlayers() {
        assertTrue(league.addTeam(t1));
    }

    @Test
    public void addTeamWithNoCoaches() {

    }

    @Test
    public void addTeamWithNoManagers() {

    }

    @Test
    public void addTooManyPlayers() {

        for (int i = 0; i < 20; ++i){
            t1.addPlayer(new Player("Name" + i, "1234567890"));
        }

        assertThrows(TeamException.class, () -> t1.addPlayer(new Player("Name21", "3457638746")));
    }

    @Test
    public void addTooManyCoaches() {

    }

    @Test
    public void addTooManyManagers() {

    }
}
