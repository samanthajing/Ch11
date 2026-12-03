public class Duration {
	private int hours, minutes, seconds;
	
	public Duration (int hours, int minutes, int seconds) {
		this.seconds = seconds%60;
		this.minutes = minutes%60 + seconds/60;
		this.hours = hours + minutes/60;
	}
	public Duration (int totalSeconds) {
		hours = totalSeconds/3600;
		minutes = totalSeconds/60%60;
		seconds = totalSeconds%60;
	}
	public int getHours() {
		return hours;
	}
	public int getMinutes() {
		return minutes;
	}
	public int getSeconds() {
		return seconds;
	}
	public int getTotalSeconds() {
		return hours*3600 + minutes*60 + seconds;
	}
	public Duration add(Duration other) {
		int totalSeconds = getTotalSeconds()+other.getTotalSeconds();
		Duration sum = new Duration (totalSeconds);
		return sum;
	}
	public void increment(int seconds) {
		int totalSeconds = getTotalSeconds()+seconds;
		hours = totalSeconds/3600;
		minutes = totalSeconds/60%60;
		this.seconds = totalSeconds%60;
	}
	public boolean equals(Duration other) {
		int dTotals = hours*3600+minutes*60+seconds;
		int oTotals = other.getTotalSeconds();
		return dTotals == oTotals; 
	}
	public String toString() {
		return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
	}
	public String twoDigits(int n) {
		if (n<10) {
			return "0" + n;
		} else {
			return "" + n;
		}
	}
}

