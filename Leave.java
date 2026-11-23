import java.util.ArrayList;

public class Leave implements Comparable<Leave> {
    private Day startDay;
    private Day endDay;

    public Leave(String startStr, String endStr) {
        this.startDay = new Day(startStr);
        this.endDay = new Day(endStr);
    }

    public Day getStartDay() {
        return startDay;
    }

    public Day getEndDay() {
        return endDay;
    }

    public int getDayCount() {
        int count = 0;
        Day current = startDay.clone();
        
        while (current.compareTo(endDay) <= 0) {
            count++;
            current = current.addDays(1);
        }
        return count;
    }

    public boolean isCurrentOrComing() {
        Day today = SystemDate.getInstance();
        return endDay.compareTo(today) >= 0;
    }

    @Override
    public int compareTo(Leave other) {
        return this.startDay.compareTo(other.startDay);
    }

    @Override
    public String toString() {
        return startDay + " to " + endDay;
    }
}