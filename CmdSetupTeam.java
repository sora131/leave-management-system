public class CmdSetupTeam extends RecordedCommand {

    private Employee e;
    private Team t;

    @Override
    public void execute(String[] cmdParts) throws ExTeamExsit, ExEmployeeAssigned, ExNotFound {
        Company co = Company.getInstance();
        e = co.searchEmployee(cmdParts[2]);
        if (e == null) {
            throw new ExNotFound("Employee not found!");
        }
        t = co.findTeamWithLeader(e);
        if (t != null) {
            throw new ExEmployeeAssigned(t);
        }

        if (co.searchTeam(cmdParts[1]) != null) {
            throw new ExTeamExsit();
        }
        co.checkEmployeeNotAssigned(e);
        t = co.createTeam(cmdParts[1], e);
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    @Override
    public void undoMe() {
        Company co = Company.getInstance();
        co.removeTeam(t);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        Company co = Company.getInstance();
        co.addTeam(t);
        addUndoCommand(this);
    }

}
