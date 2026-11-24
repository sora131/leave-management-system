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
            System.out.println("--");
        } else {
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

    public void checkOverlapped(Leave newLeave) throws ExOverlappedLeaves {
        for (Leave existing : leaves) {
            if (newLeave.getStartDay().compareTo(existing.getEndDay()) <= 0 &&
                    newLeave.getEndDay().compareTo(existing.getStartDay()) >= 0) {
                throw new ExOverlappedLeaves(existing);
            }
        }
    }

    public void checkSufficientLeaves(Leave newLeave) throws ExInsufficientLeaves {
        int needed = newLeave.getDayCount();
        int remaining = getRemainingLeaves();
        if (needed > remaining) {
            throw new ExInsufficientLeaves(remaining);
        }
    }

    public int getRemainingLeaves() {
        int used = 0;
        for (Leave l : leaves) {
            used += l.getDayCount();
        }
        return annualLeaves - used;
    }

    public ArrayList<Leave> getAllLeaves() {
        return leaves;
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
