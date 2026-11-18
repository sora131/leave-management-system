public class CmdstartNewDay extends RecordedCommand {

    private String sDay1, sDay2;

    @Override
    public void execute(String[] cmdParts) {
        SystemDate sd = SystemDate.getInstance();
        sDay1 = sd.toString();
        sDay2 = cmdParts[1];
        sd.set(cmdParts[1]);
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    @Override
    public void undoMe() {
        SystemDate sd = SystemDate.getInstance();
        sd.set(sDay1);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        SystemDate sd = SystemDate.getInstance();
        sd.set(sDay2);
        addUndoCommand(this);
    }

}
