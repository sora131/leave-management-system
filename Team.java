import java.util.ArrayList;
import java.util.Collections;

public class Team implements Comparable<Team> {
    private String teamName;
    private Employee head;
    private Day dateSetup;
    private ArrayList<Employee> members;

    public Team(String n, Employee hd) {
        teamName = n;
        head = hd;
        dateSetup = SystemDate.getInstance().clone();
        members = new ArrayList<>();
    }

    public String getTeamMember() {
        String str = head.getName();
        for (Employee e : members) {
            str = str + ", " + e.getName();
        }
        return str;
    }

    public String getTeamNameAndMember() {
        return String.format("%s (%s)", teamName, this.getTeamMember());
    }

    public String getTeamName() {
        return teamName;
    }

    public Employee getTeamHead() {
        return head;
    }

    public double getAverageProjectCount(Project p, ArrayList<Project> allProjects) {

        double lifetime = p.getStartDay().dayDifference(p.getEndDay());

        double overlapDays = 0.0;

        for (Project existingProject : allProjects) {
            if (existingProject != p && existingProject.getTeam() == this) {
                overlapDays += overlapDays(p.getStartDay(), p.getEndDay(), existingProject.getStartDay(),
                        existingProject.getEndDay());
            }
        }

        return overlapDays / lifetime;
    }

    public void addMember(Employee e) {
        members.add(e);
        Collections.sort(members);
    }

    public void removeMember(Employee e) {
        members.remove(e);
    }

    public boolean isTeamHead(Employee e) {
        return head.equals(e);
    }

    public void getAllTeamMembers() {
        System.out.printf("%-10s%-10s%-13s\n", "Role", "Name", "Current/Coming Leaves");
        ArrayList<Employee> all = new ArrayList<>();
        all.add(head);
        all.addAll(members);
        for (Employee e : all) {
            String role;
            if (e.equals(head)) {
                role = "Leader";
            } else {
                role = "Member";
            }
            System.out.printf("%-10s%-10s", role, e.getName());
            e.listLeaves();
        }
    }

    public ArrayList<Employee> getTeamMembers() {
        ArrayList<Employee> membersWithHead = new ArrayList<>();
        membersWithHead.add(head);
        membersWithHead.addAll(members);
        return membersWithHead;
    }

    public double getAverageManpower(Project p, ArrayList<Leave> noLeavesNeeded) {
        double lifetime = p.getStartDay().dayDifference(p.getEndDay());

        double totalAvailable = 0.0;

        for (Employee employee : getTeamMembers()) {
            double unavailable = 0.0;

            for (Leave leave : employee.getAllLeaves()) {
                unavailable += overlapDays(p.getStartDay(), p.getEndDay(), leave.getStartDay(), leave.getEndDay());
            }

            totalAvailable += 1.0 - unavailable / lifetime;
        }

        return totalAvailable;
    }

    private static int overlapDays(Day periodStart, Day periodEnd, Day period2Start, Day period2End) {

        Day overlapStart;
        if (periodStart.compareTo(period2Start) >= 0) {
            overlapStart = periodStart;
        } else {
            overlapStart = period2Start;
        }

        Day overlapEnd;
        if (periodEnd.compareTo(period2End) <= 0) {
            overlapEnd = periodEnd;
        } else {
            overlapEnd = period2End;
        }

        if (overlapStart.compareTo(overlapEnd) > 0) {
            return 0;
        }

        return overlapStart.dayDifference(overlapEnd);
    }

    public double getPredictedLoadingFactor(Project p, ArrayList<Project> allProjects) {

        double lifetime = p.getStartDay().dayDifference(p.getEndDay());

        double averageManpower = getAverageManpower(p, null);

        double projectTime = 0.0;

        for (Project existingProject : allProjects) {
            if (existingProject != p && existingProject.getTeam() == this) {

                projectTime += overlapDays(p.getStartDay(), p.getEndDay(), existingProject.getStartDay(),
                        existingProject.getEndDay());
            }
        }

        double averageProjectCount = projectTime / lifetime;
        return (1.0 + averageProjectCount) / averageManpower;
    }

    public boolean hasMember(Employee e) {
        if (head.equals(e)) {
            return true;
        }
        return members.contains(e);
    }

    public static void list(ArrayList<Team> list) {
        System.out.printf("%-15s%-10s%-13s\n", "Team Name", "Leader", "Setup Date");
        for (Team t : list)
            System.out.printf("%-15s%-10s%-13s\n", t.teamName, t.head.getName(), t.dateSetup);
    }

    @Override
    public int compareTo(Team another) {
        return this.teamName.compareTo(another.teamName);
    }
}
