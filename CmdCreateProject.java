public class CmdCreateProject extends RecordedCommand{

    private Project p;

    @Override
    public void execute(String[] cmdParts) {
        Company co = Company.getInstance();
        p = co.createProject(cmdParts[1], cmdParts[2], Integer.parseInt(cmdParts[3]));
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    @Override
    public void undoMe() {
        Company co = Company.getInstance();
        co.removeProject(p);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        Company co = Company.getInstance();
        co.addProject(p);
        addUndoCommand(this);
    }

}
