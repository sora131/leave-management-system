import java.util.ArrayList;
import java.util.Collections;

public class Company {
    private ArrayList<Employee> allEmployees;
    private ArrayList<Team> allTeams;
    private ArrayList<Project> allProjects;
    private ArrayList<Leave> allLeaves;

    private static Company instance = new Company();

    private Company() {
        this.allEmployees = new ArrayList<Employee>();
        this.allTeams = new ArrayList<Team>();
        this.allProjects = new ArrayList<>();
        this.allLeaves = new ArrayList<>();
    }

    public static Company getInstance() {
        return instance;
    }

    public Employee createEmployee(String n, int al)
    {
        Employee e = new Employee(n, al);
        allEmployees.add(e);
        Collections.sort(allEmployees);
        return e;
    }

    public Employee searchEmployee(String target){
        for (Employee e : allEmployees) {
            if (e.getName().equals(target)) {
                return e;
            }
        }
        return null;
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

    public Team createTeam(String teamName, String headName)
    {
        Employee e = Employee.searchEmployee(allEmployees, headName);
        Team t = new Team(teamName, e);
        allTeams.add(t);
        Collections.sort(allTeams);
        return t;
    }

    public Team searchTeam(String target){
        for(Team t: allTeams){
            if (t.getTeamName().equals(target)) {
                return t;
            }
        }
        return null;
    }

    public Team leaderInTeam(String target){
        for (Team t : allTeams) {
            if (t.getTeamHead().getName().equals(target)) {
                return t;
            }
        }
        return null;
    }

    public void removeTeam(Team t){
        allTeams.remove(t);
    }

    public void addTeam(Team t){
        allTeams.add(t);
        Collections.sort(allTeams);
    } 
    
    public void listTeams() {
        Team.list(allTeams);
    }

    public Project searchProject(String code) {
        for (Project p : allProjects) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }
        return null;
    }

    public Project createProject(String c, String startDayStr, int duration){
        Project p = new Project(c, startDayStr, duration);
        allProjects.add(p);
        Collections.sort(allProjects);
        return p;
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

    public Leave createLeave(String strDay, String endDay) {
        Leave l = new Leave(strDay, endDay);
        allLeaves.add(l);
        Collections.sort(allLeaves);
        return l;
    }

    public void removeLeave(Leave l){
        allLeaves.remove(l);
    }

    public void addLeave(Leave l){
        allLeaves.add(l);
        Collections.sort(allLeaves);
    }

	// public void listAllLeave() {
	// 	Leave.list(allLeaves);
	// }

    public void listEmployeesLeave(Employee e) {
        System.out.printf("%s: ", e.getName());
    }

}
