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

    public Employee createEmployee(String n, int al) {
        Employee e = new Employee(n, al);
        allEmployees.add(e);
        Collections.sort(allEmployees);
        return e;
    }

    public Employee searchEmployee(String target) {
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

    public Team createTeam(String teamName, Employee head) {
        Team t = new Team(teamName, head);
        allTeams.add(t);
        Collections.sort(allTeams);
        return t;
    }

    public Team searchTeam(String target) {
        for (Team t : allTeams) {
            if (t.getTeamName().equals(target)) {
                return t;
            }
        }
        return null;
    }

    public void checkEmployeeNotAssigned(Employee target) throws ExEmployeeAssigned {
        for (Team t : allTeams) {
            if (t.hasMember(target)) {
                throw new ExEmployeeAssigned(t, target);
            }
        }
    }

    public Team findTeamWithLeader(Employee head) {
        for (Team t : allTeams) {
            if (t.getTeamHead().getName().equals(head)) {
                return t;
            }
        }
        return null;
    }

    public void removeTeam(Team t) {
        allTeams.remove(t);
    }

    public void addTeam(Team t) {
        allTeams.add(t);
        Collections.sort(allTeams);
    }

    public void listTeams() {
        Team.list(allTeams);
    }

    public Project searchProject(String code) {
        for (Project p : allProjects) {
            if (p.toString().equals(code)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Project> getAllProjects() {
        return allProjects;
    }

    public Team findSuitableTeam(Project p) {
        return findMostSuitableTeam(p, allProjects);
    }

    public Team findMostSuitableTeam(Project p, ArrayList<Project> allProjects) {

        Team bestTeam = null;
        double lowestLoadingFactor = Double.MAX_VALUE;

        for (Team team : allTeams) {
            double loadingFactor = team.getPredictedLoadingFactor(p, allProjects);

            if (loadingFactor < lowestLoadingFactor || (loadingFactor == lowestLoadingFactor && bestTeam != null
                    && team.getTeamName().compareTo(bestTeam.getTeamName()) < 0)) {
                lowestLoadingFactor = loadingFactor;
                bestTeam = team;
            }
        }

        return bestTeam;
    }

    public void suggestProjectTeam(Project p) {
        Team bestTeam = findSuitableTeam(p);

        System.out.printf("During the period of project %s (%s):\n", p, p.getDate());

        System.out.print("  Average manpower (m) and count of existing projects (p) of each team:\n");

        for (Team team : allTeams) {
            double manpower = team.getAverageManpower(p, null);

            double projectCount = team.getAverageProjectCount(p, allProjects);

            System.out.printf("    %s: m = %.2f workers, p = %.2f projects\n", team.getTeamName(), manpower,
                    projectCount);
        }

        System.out.printf("  Projected loading factor when a team takes this project %s:\n", p);

        for (Team team : allTeams) {
            double loadingFactor = team.getPredictedLoadingFactor(p, allProjects);

            System.out.printf("    %s: (p+1)/m = %.2f\n", team.getTeamName(), loadingFactor);
        }

        System.out.printf("Conclusion: %s should be assigned to %s for best balancing of loading\n", p,
                bestTeam.getTeamName());
    }

    public Project createProject(String c, String startDayStr, int duration) {
        Project p = new Project(c, startDayStr, duration);
        allProjects.add(p);
        Collections.sort(allProjects);
        return p;
    }

    public void removeProject(Project p) {
        allProjects.remove(p);
    }

    public void addProject(Project p) {
        allProjects.add(p);
        Collections.sort(allProjects);
    }

    public void listProject() {
        Project.list(allProjects);
    }

    public void checkLeaveInFinalStage(Employee employee, Leave leave)
            throws ExLeaveInFinalStage {

        for (Project project : allProjects) {
            Team team = project.getTeam();

            if (team != null && team.hasMember(employee) && project.overlapsFinalStage(leave)) {
                throw new ExLeaveInFinalStage(project);
            }
        }
    }

    public void listAllLeaves() {
        for (Employee e : allEmployees) {
            System.out.printf("%s: ", e.getName());
            e.listLeaves();
        }
    }

    public void listLeavesForEmployee(Employee e) {
        e.listLeaves();
    }

}
