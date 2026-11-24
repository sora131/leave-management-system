public class CmdSuggestProjectTeam implements Command {

    @Override
    public void execute(String[] cmdParts) throws ExNotFound {
        Company co = Company.getInstance();
        Project p = co.searchProject(cmdParts[1]);

        if (p == null) {
            throw new ExNotFound("Project not found!");
        }

        co.suggestProjectTeam(p);

    }

}
