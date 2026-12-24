
public class AppointmentDetails {

    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {

        this.date = isValid(date) ? date : "Not assigned";
        this.time = isValid(time) ? time : "Not assigned";
        this.room = isValid(room) ? room : "Not assigned";
    }

    private boolean isValid(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Date: " + date +
                ", Time: " + time +
                ", Room: " + room;
    }
}
