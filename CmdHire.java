public class CmdHire implements Command {
    private final Company company;
    private final Employee employee;

    CmdHire(Company company, String name, int annualLeaves) {
        this.company = company;
        this.employee = new Employee(name, annualLeaves);
    }

    @Override
    public void execute() {
        company.addEmployee(employee);
    }

    @Override
    public void undo() {
        company.removeEmployee(employee);
    }

}
