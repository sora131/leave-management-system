import java.util.ArrayList;
import java.util.Collections;

public class Team implements Comparable<Team> {
    private String teamName;
    private Employee head;
    private Day dateSetup;
    private boolean getAssign = false;
    private ArrayList<Employee> members;

    public Team(String n, Employee hd) {
        teamName = n;
        head = hd;
        dateSetup = SystemDate.getInstance().clone();
        members = new ArrayList<>();
    }

    public String getTeamNameAndLeader() {
        return String.format("%s (%s)", teamName, head.getName());
    }

    public String getTeamName() {
        return teamName;
    }

    public Employee getTeamHead() {
        return head;
    }

    public void addMember(Employee e) {
        members.add(e);
        Collections.sort(members);
    }

    public void removeMember(Employee e) {
        members.remove(e);
    }

    public boolean isTeamHead(Employee e) {
        return head == e;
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
            }else{
                role = "Member";
            }
            System.out.printf("%-10s%-10s", role, e.getName());
            e.listLeaves();
        }
    }

    public boolean hasMember(Employee e) {
        if (head == e) {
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

    public boolean getAssign() {
        return getAssign;
    }

}
