public class CmdSetupTeam extends RecordedCommand{

    private Team t;

    @Override
    public void execute(String[] cmdParts) {
        Company co = Company.getInstance();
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
