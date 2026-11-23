public class CmdTakeLeave extends RecordedCommand {

    private Employee e;
    private Leave l;
    

    @Override
    public void execute(String[] cmdParts){
        Company co = Company.getInstance();
        e = co.searchEmployee(cmdParts[1]);
        l = co.createLeave(cmdParts[2], cmdParts[3]);
        if (e.takeLeave(l.getDayCount())) {
            System.out.printf("Done.  %s's remaining annual leave: %d days\n", e.getName(), e.getRemainAnnualLeave());
        }
    }

    @Override
    public void undoMe() {
        Company co = Company.getInstance();
        co.removeLeave(l);
        e.addAnnualLeave(l.getDayCount());
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        Company co = Company.getInstance();
        co.addLeave(l);
        e.takeLeave(l.getDayCount());
        addUndoCommand(this);
    }

}
