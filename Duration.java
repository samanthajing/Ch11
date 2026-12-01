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
		int totalSeconds = 3600*(hours+other.hours)+60*(minutes+other.minutes)+seconds+other.seconds;
		Duration sum = new Duration (totalSeconds);
		return sum;
	}
	public void increment(int seconds) {
		 
	}
	public boolean equals(Duration other) {
		int dTotals = hours*3600+minutes*60+seconds;
		int oTotals = other.getTotalSeconds();
		return dTotals == oTotals; 
	}
	public String toString() {
		return hours + ":" + minutes + ":" + seconds;
	}
	public int twoDigits {
		
	}
	
}
