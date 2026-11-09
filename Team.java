import java.util.ArrayList;

public class Team implements Comparable<Team>{
    private String teamName;
    private Employee head;
    private Day dateSetup;
 
    public Team(String n, Employee hd) {
        teamName = n;
        head = hd;
        dateSetup = SystemDate.getInstance().clone();
    }

    @Override
    public int compareTo(Team another) {
        return this.teamName.compareTo(another.teamName);
    }
}
