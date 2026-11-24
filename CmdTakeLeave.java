public class CmdTakeLeave extends RecordedCommand {

    private Employee e;
    private Leave l;

    @Override
    public void execute(String[] cmdParts) throws ExLeaveInFinalStage {
        Company co = Company.getInstance();
        try {
            e = co.searchEmployee(cmdParts[1]);
            l = new Leave(cmdParts[2], cmdParts[3]);

            e.checkOverlapped(l);
            e.checkSufficientLeaves(l);
            co.checkLeaveInFinalStage(e, l);

            e.addLeave(l);
            addUndoCommand(this);
            clearRedoList();
            System.out.printf("Done.  %s's remaining annual leave: %d days\n", e.getName(), e.getRemainingLeaves());
        } catch (ExOverlappedLeaves | ExInsufficientLeaves ex) {
            System.out.println(ex.getMessage());
        }

    }

    @Override
    public void undoMe() {
        e.removeLeave(l);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        e.addLeave(l);
        addUndoCommand(this);
    }

}
