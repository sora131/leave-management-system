public class ExEmployeeAssigned extends Exception{
    private Team team;

    public ExEmployeeAssigned(Team t){
        team = t;
    }

    public String getMessage(){
        return team.getTeamHead().getName() + " has already joined another team: " + team.getTeamName();
    }
}
