public class CmdSetupTeam extends RecordedCommand{

    private Team t;

    @Override
    public void execute(String[] cmdParts) throws ExTeamExsit, ExEmployeeAssigned, ExNotFound {
        Company co = Company.getInstance();
        if (co.searchEmployee(cmdParts[2]) == null) {
            throw new ExNotFound("Employee not found!");
        }
        t = co.leaderInTeam(cmdParts[2]);
        if (t != null) {
            throw new ExEmployeeAssigned(t);
        }
        
        if (co.searchTeam(cmdParts[1]) != null) {
            throw new ExTeamExsit();
        }

        
        
        t = co.createTeam(cmdParts[1], cmdParts[2]);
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
