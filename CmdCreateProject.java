public class CmdCreateProject extends RecordedCommand {

    private Project p;

    @Override
    public void execute(String[] cmdParts) throws ExProjectExsit, ExInvalidInput {
        Company co = Company.getInstance();

        if (co.searchProject(cmdParts[1]) != null) {
            throw new ExProjectExsit();
        }

        try {
            p = co.createProject(cmdParts[1], cmdParts[2], Integer.parseInt(cmdParts[3]));
        } catch (NumberFormatException ex) {
            throw new ExInvalidInput("Wrong number format for project duration!");
        }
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
