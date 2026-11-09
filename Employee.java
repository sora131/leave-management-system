import java.util.ArrayList;

public class Employee implements Comparable<Employee> {
    private String name;
    private int annualLeaves;
 
    public Employee(String n, int yle) {
        name = n;
        annualLeaves = yle;
    }
 
    public String getName() {
        return name;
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
        if (this.name.equals(another.name))
            return 0;
        else if (this.name.compareTo(another.name) > 0)
            return 1;
        else
            return -1;
    }
}
