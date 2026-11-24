import java.util.ArrayList;
import java.util.Collections;

public class Employee implements Comparable<Employee> {
    private String name;
    private int annualLeaves;
    private ArrayList<Leave> leaves;

    public Employee(String n, int yle) {
        name = n;
        annualLeaves = yle;
        leaves = new ArrayList<Leave>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Leave> getCurrentAndComingLeaves() {
        ArrayList<Leave> result = new ArrayList<>();
        for (Leave l : leaves) {
            if (l.isCurrentOrComing()) {
                result.add(l);
            }
        }
        return result;
    }

    public void listLeaves() {
        ArrayList<Leave> currentLeaves = getCurrentAndComingLeaves();

        if (currentLeaves.isEmpty()) {
            System.out.println(name + ": --");
        } else {
            System.out.print(name + ": ");
            for (int i = 0; i < currentLeaves.size(); i++) {
                if (i > 0)
                    System.out.print(", ");
                System.out.print(currentLeaves.get(i));
            }
            System.out.println();
        }
    }

    public void addLeave(Leave leave) {
        leaves.add(leave);
        Collections.sort(leaves);
    }

    public void removeLeave(Leave leave) {
        leaves.remove(leave);
    }

    public int getRemainingLeaves() {
        int used = 0;
        for (Leave l : leaves) {
            used += l.getDayCount();
        }
        return annualLeaves - used;
    }

    @Override
    public String toString() {
        if (annualLeaves == 0) {
            return name;
        }
        return name + " (Entitled Annual Leaves: " + annualLeaves + " days)";
    }

    public static Employee searchEmployee(ArrayList<Employee> list, String nameToSearch) {
        for (Employee e : list) {
            if (e.getName().equals(nameToSearch)) {
                return e;
            }
        }
        return null;
    }

    @Override
    public int compareTo(Employee another) {
        return this.name.compareTo(another.name);
    }

    public static void list(ArrayList<Employee> allEmployees) {
        for (Employee e : allEmployees) {
            System.out.printf("%s (Entitled Annual Leaves: %d days)\n", e.name, e.annualLeaves);
        }
    }
}
