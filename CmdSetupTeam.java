public class CmdSetupTeam implements Command {
    private final Company company;
    private final Team team;

    CmdSetupTeam(Company company, String teamName, String headName) {
        this.company = company;
        this.team = new Team(teamName,
                company.findEmployee(headName));
    }

    @Override
    public void execute() {
        company.addTeam(team);
    }

    @Override
    public void undo() {
        company.removeTeam(team);
    }

}
