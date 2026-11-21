public class ExTeamExsit extends Exception {
    public ExTeamExsit(){
        super();
    }

    public String getMessage(){
        return "Team already exists!";
    }
}
