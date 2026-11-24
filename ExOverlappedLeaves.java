public class ExOverlappedLeaves extends Exception {

    public ExOverlappedLeaves(Leave l) {
        super("Leave overlapped: The leave period " + l + " is found!");
    }
}