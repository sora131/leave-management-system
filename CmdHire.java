public class CmdHire extends RecordedCommand{

    private Employee e;

    @Override
    public void execute(String[] cmdParts) throws ExEmployeeExsit, ExInvalidInput {
        Company co = Company.getInstance();
        if (co.searchEmployee(cmdParts[1]) != null) {
            throw new ExEmployeeExsit();
        }
        
        try {
            e = co.createEmployee(cmdParts[1], Integer.parseInt(cmdParts[2]));
        } catch (NumberFormatException e) {
            throw new ExInvalidInput("Wrong number format for annual leaves!");
        } 
        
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
