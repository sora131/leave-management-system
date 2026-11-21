import java.util.ArrayList;

public class Project implements Comparable<Project>{
    private String code;        
    private Day startDay;       
    private Day endDay;
    private Team team = null;

    public Project(String c, String startDayStr, int duration){
        this.code = c;
        this.startDay = new Day(startDayStr);
        this.endDay = this.startDay.addDays(duration - 1);
    }

    public static void list(ArrayList<Project> list){
        System.out.printf("%-9s%-13s%-13s%-13s\n", "Project", "Start Day", "End Day", "Team");
        for (Project p : list) {
            if (p.team == null) {
                System.out.printf("%-9s%-13s%-13s%-13s\n", p.code, p.startDay, p.endDay, "--");
            }else{
                System.out.printf("%-9s%-13s%-13s%-13s\n", p.code, p.startDay, p.endDay, p.team.getTeamNameAndLeader());
            }
        }
    }

    public void assignTeam(Team t){
        team = t;
    }

    @Override 
    public int compareTo(Project another){
        return this.code.compareTo(another.code);
    }

    @Override 
    public String toString(){
        return code;
    }

    public String getCode() {
        return code;
    }
}
