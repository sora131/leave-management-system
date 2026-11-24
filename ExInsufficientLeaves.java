public class ExInsufficientLeaves extends Exception {
    public ExInsufficientLeaves(int remaining) {
        super("Insufficient balance of annual leave. " + remaining + " days left only!");
    }
}
