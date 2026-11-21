import java.util.ArrayList;
import java.util.Collections;

public class Company {
    private ArrayList<Employee> allEmployees;
    private ArrayList<Team> allTeams;
    private ArrayList<Project> allProjects;

    private static Company instance = new Company();

    private Company() {
        this.allEmployees = new ArrayList<Employee>();
        this.allTeams = new ArrayList<Team>();
        this.allProjects = new ArrayList<>();
    }

    public static Company getInstance() {
        return instance;
    }

    public void listTeams() {
        Team.list(allTeams);
    }

    public Employee createEmployee(String n, int al)
    {
        Employee e = new Employee(n, al);
        allEmployees.add(e);
        Collections.sort(allEmployees);
        return e;
    }

    public Team createTeam(String teamName, String headName)
    {
        Employee e = Employee.searchEmployee(allEmployees, headName);
        Team t = new Team(teamName, e);
        allTeams.add(t);
        Collections.sort(allTeams);
        return t;
    }

    public Project createProject(String c, String startDayStr, int duration){
        Project p = new Project(c, startDayStr, duration);
        allProjects.add(p);
        Collections.sort(allProjects);
        return p;
    }

    public void listEmployees() {
        Employee.list(allEmployees);
    }

    public void addEmployee(Employee e) {
        allEmployees.add(e);
        Collections.sort(allEmployees);
    }

    public void removeEmployee(Employee e) {
        allEmployees.remove(e); 
    }

    public void removeTeam(Team t){
        allTeams.remove(t);
    }

    public void addTeam(Team t){
        allTeams.add(t);
        Collections.sort(allTeams);
    } 

    public void removeProject(Project p){
        allProjects.remove(p);
    }

    public void addProject(Project p){
        allProjects.add(p);
        Collections.sort(allProjects);
    }

    public void listProject(){
        Project.list(allProjects);
    }
    
    public Project searchProject(String code) {
        for (Project p : allProjects) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }
        return null;
    }

    public Team searchTeam(String target){
        for(Team t: allTeams){
            if (t.getTeamName().equals(target)) {
                return t;
            }
        }
        return null;
    }
}
