public class ExInsufficientLeaves extends Exception{
    public ExInsufficientLeaves(int remaining) {
        super("Insufficient balance of annual leave. The employee only has " + remaining + " days left!");
    }
}
