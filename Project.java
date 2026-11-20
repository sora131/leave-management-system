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
}
