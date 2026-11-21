public class CmdAssign extends RecordedCommand {

    private Project p;
    private Team t;

    @Override
    public void execute(String[] cmdParts) throws ExNotFound {
        Company co = Company.getInstance();
        p = co.searchProject(cmdParts[1]);
        t = co.searchTeam(cmdParts[2]);
        if (p == null) {
            throw new ExNotFound("Project not found!");
        }
        if (t == null) {
            throw new ExNotFound("Team not found!");
        }
        p.assignTeam(t);

        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    @Override
    public void undoMe() {
        p.assignTeam(null);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        p.assignTeam(t);
        ;
        addUndoCommand(this);
    }
}
