public class CmdHire extends RecordedCommand{

    private Employee e;

    @Override
    public void execute(String[] cmdParts) {
        Company co = Company.getInstance();
        e = co.createEmployee(cmdParts[1], Integer.parseInt(cmdParts[2]));
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    @Override
    public void undoMe() {
        Company co = Company.getInstance();
        co.removeEmployee(e);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        Company co = Company.getInstance();
        co.addEmployee(e);
        addUndoCommand(this);
    }

}
