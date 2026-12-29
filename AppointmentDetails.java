package hospitalmanagementsystem;

public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = valid(date) ? date.trim() : "Not assigned";
        this.time = valid(time) ? time.trim() : "Not assigned";
        this.room = valid(room) ? room.trim() : "Not assigned";
    }

    private boolean valid(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getRoom() { return room; }

    @Override
    public String toString() {
        return "date='" + date + "', time='" + time + "', room='" + room + "'";
    }
}
