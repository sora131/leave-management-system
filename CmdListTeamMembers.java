public class CmdListTeamMembers implements Command {

    private Team t;

    @Override
    public void execute(String[] cmdParts) {
        Company co = Company.getInstance();
        t = co.searchTeam(cmdParts[1]);
        t.getAllTeamMembers();
    }

}
