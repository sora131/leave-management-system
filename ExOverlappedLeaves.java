public class ExOverlappedLeaves extends Exception {

    public ExOverlappedLeaves() {
        super("The leave is overlapped with an existing leave period!");
    }
}