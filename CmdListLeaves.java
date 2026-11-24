public class CmdListLeaves implements Command {

    Employee e;

    @Override
    public void execute(String[] cmdParts) {
        Company co = Company.getInstance();
        if (cmdParts.length == 1) {
            co.listAllLeaves();
        } else {
            e = co.searchEmployee(cmdParts[1]);
            System.out.printf("%s: ", e.getName());
            co.listLeavesForEmployee(e);
        }
    }

}
