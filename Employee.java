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
        return this.name.compareTo(another.name);
    }

    public static void list(ArrayList<Employee> allEmployees) {
        for(Employee e: allEmployees){
            System.out.printf("%s (Entitled Annual Leaves: %d days)\n", e.name, e.annualLeaves);
        }
    }
}
