public class Time {
    private int hours;
    private int minutes;

    public Time() {
        this.hours = 1;
        this.minutes = 0;
    }

    public Time(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
        minutesOverflow();
    }

    public int getMinutes() {
        return (hours * 60) + minutes;
    }

    public int getHours() {
        return hours + (minutes / 60);
    }

    public String toString() {
        return hours + ":" + String.format("%02d", minutes);
    }

    private void minutesOverflow() {
        if (minutes >= 60) {
            hours += minutes / 60;
            minutes = minutes % 60;
        }
    }
}