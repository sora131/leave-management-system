public class Day implements Cloneable, Comparable<Day> {

	private int year;
	private int month;
	private int day;
	private static final String MonthNames = "JanFebMarAprMayJunJulAugSepOctNovDec";

	public void set(String sDay) {
		String[] sDayParts = sDay.split("-");
		this.day = Integer.parseInt(sDayParts[0]);
		this.year = Integer.parseInt(sDayParts[2]);
		this.month = MonthNames.indexOf(sDayParts[1]) / 3 + 1;
	}

	public Day(String sDay) {
		this.set(sDay);
	}

	public Day(int y, int m, int d) {
		this.year = y;
		this.month = m;
		this.day = d;
	}

	@Override
	public String toString() {
		return day + "-" + MonthNames.substring((month - 1) * 3, (month) * 3) + "-" + year;
	}

	@Override
	public Day clone() {
		Day copy = null;
		try {
			copy = (Day) super.clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		return copy;
	}

	public int toInteger() {
		return year * 10000 + month * 100 + day;
	}

	@Override
	public int compareTo(Day another) {
		if (this.toInteger() == another.toInteger()) {
			return 0;
		} else if (this.toInteger() - another.toInteger() > 0) {
			return 1;
		} else {
			return -1;
		}
	}

	public Day addDays(int days) {
		Day result = this.clone();

		for (int i = 0; i < days; i++) {
			result.day++;

			if (!valid(result.year, result.month, result.day)) {
				result.day = 1;
				result.month++;

				if (result.month > 12) {
					result.month = 1;
					result.year++;
				}
			}
		}
		return result;
	}

	static public boolean isLeapYear(int y) {
		if (y % 400 == 0)
			return true;
		else if (y % 100 == 0)
			return false;
		else if (y % 4 == 0)
			return true;
		else
			return false;
	}

	public Day subtractDays(int days) {
		Day result = this.clone();

		for (int i = 0; i < days; i++) {
			result.day--;

			if (!valid(result.year, result.month, result.day)) {
				result.month--;
				if (result.month < 1) {
					result.month = 12;
					result.year--;
				}

				switch (result.month) {
					case 1:
					case 3:
					case 5:
					case 7:
					case 8:
					case 10:
					case 12:
						result.day = 31;
						break;
					case 4:
					case 6:
					case 9:
					case 11:
						result.day = 30;
						break;
					case 2:
						result.day = isLeapYear(result.year) ? 29 : 28;
						break;
				}
			}
		}

		return result;
	}

	static public boolean valid(int y, int m, int d) {
		if (m < 1 || m > 12 || d < 1)
			return false;
		switch (m) {
			case 1:
			case 3:
			case 5:
			case 7:
			case 8:
			case 10:
			case 12:
				return d <= 31;
			case 4:
			case 6:
			case 9:
			case 11:
				return d <= 30;
			case 2:
				if (isLeapYear(y))
					return d <= 29;
				else
					return d <= 28;
		}
		return false;
	}

	public int dayDifference(Day another) {
		int count = 1;
		Day current = this.clone();

		while (current.compareTo(another) < 0) {
			current = current.addDays(1);
			count++;
		}

		return count;
	}
}