public class Passenger {
    private String ticketId;
    private String name;
    private String seat;
    private boolean vip;

    public Passenger(String ticketId, String name, String seat, boolean vip) {
        this.ticketId = ticketId;
        this.name = name;
        this.seat = seat;
        this.vip = vip;
    }

    public String getTicketId() { return ticketId; }
    public String getName() { return name; }
    public String getSeat() { return seat; }
    public boolean isVip() { return vip; }

    // Turns this passenger into one line of text for the file
    public String toFileLine() {
        return ticketId + "|" + name + "|" + seat + "|" + vip;
    }

    // Builds a passenger from one line of text read from the file
    public static Passenger fromFileLine(String line) {
        String[] parts = line.split("\\|");
        return new Passenger(parts[0], parts[1], parts[2], Boolean.parseBoolean(parts[3]));
    }

    @Override
    public String toString() {
        String type = vip ? "VIP" : "Regular";
        return "Ticket: " + ticketId + " | Name: " + name + " | Seat: " + seat + " | " + type;
    }
}