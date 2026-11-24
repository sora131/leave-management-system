public class ExEmployeeAssigned extends Exception {

    public ExEmployeeAssigned(Team t) {
        super(t.getTeamHead().getName() + " has already joined another team: " + t.getTeamName());
    }

    public ExEmployeeAssigned(Team t, Employee employee) {
        super(employee.getName()
                + " has already joined another team: "
                + t.getTeamName());
    }
}
