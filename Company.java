import java.util.ArrayList;
import java.util.Collections;

public class Company {
    private ArrayList<Employee> allEmployees;
    private ArrayList<Team> allTeams;
 
    private static Company instance = new Company();
 
    private Company() {
        this.allEmployees = new ArrayList<Employee>();
        this.allTeams = new ArrayList<Team>();
    }
 
    public static Company getInstance() {
        return instance;
    }

    public void addEmployee(Employee e) {
        allEmployees.add(e);
        Collections.sort(allEmployees);
    }
 
    public void removeEmployee(Employee e) {
        allEmployees.remove(e);
    }

    public void addTeam(Team team) {
        allTeams.add(team);
        Collections.sort(allTeams);
    }
 
    public void removeTeam(Team team) {
        allTeams.remove(team);
    }
}
