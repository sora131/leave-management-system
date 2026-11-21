public class CmdSetupTeam extends RecordedCommand{

    private Team t;

    @Override
    public void execute(String[] cmdParts) throws ExTeamExsit {
        Company co = Company.getInstance();
        if (co.searchTeam(cmdParts[1]) == null) {
            t = co.createTeam(cmdParts[1], cmdParts[2]);
        }else{
            throw new ExTeamExsit();
        }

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
