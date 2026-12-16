import java.util.ArrayList;

public class PassengerManager {
    // ArrayList stores all passenger records
    private ArrayList<Passenger> passengers = new ArrayList<>();

    public void addPassenger(Passenger p) {
        passengers.add(p);
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }

    // Linear search: check each passenger one by one
    public Passenger searchByTicketId(String ticketId) {
        for (Passenger p : passengers) {
            if (p.getTicketId().equalsIgnoreCase(ticketId)) {
                return p;
            }
        }
        return null; // not found
    }

    public void displayAll() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers yet.");
            return;
        }
        for (Passenger p : passengers) {
            System.out.println(p);
        }
    }

    // Bubble sort by name: compare neighbours and swap if they are out of order
    public void sortByName() {
        int n = passengers.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                String a = passengers.get(j).getName();
                String b = passengers.get(j + 1).getName();
                if (a.compareToIgnoreCase(b) > 0) {
                    swap(j, j + 1);
                }
            }
        }
        System.out.println("Sorted by name.");
    }

    // Bubble sort by Ticket ID
    public void sortByTicketId() {
        int n = passengers.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                String a = passengers.get(j).getTicketId();
                String b = passengers.get(j + 1).getTicketId();
                if (a.compareToIgnoreCase(b) > 0) {
                    swap(j, j + 1);
                }
            }
        }
        System.out.println("Sorted by Ticket ID.");
    }

    // Swaps two passengers in the list
    private void swap(int i, int j) {
        Passenger temp = passengers.get(i);
        passengers.set(i, passengers.get(j));
        passengers.set(j, temp);
    }
}