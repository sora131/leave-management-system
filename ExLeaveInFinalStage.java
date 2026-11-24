public class ExLeaveInFinalStage extends Exception {

    public ExLeaveInFinalStage(Project project) {
        super("The leave is invalid.  Reason: Project " + project + " will be in its final stage during "
                + project.getFinalDate() + ".");
    }
}
