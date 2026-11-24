public class CmdJoinTeam extends RecordedCommand{

    private Employee e;
    private Team t;

    @Override
    public void execute(String[] cmdParts) {
        Company co = Company.getInstance();
        e = co.searchEmployee(cmdParts[1]);
        t = co.searchTeam(cmdParts[2]);
        t.addMember(e);

        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
        
    }

    @Override
    public void undoMe() {
        t.removeMember(e);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        t.addMember(e);
        addUndoCommand(this);
    }

}
