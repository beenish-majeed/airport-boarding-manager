import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PassengerManager manager = new PassengerManager();
        BoardingQueue queue = new BoardingQueue();
        boolean running = true;

        while (running) {
            System.out.println("\n===== Airport Boarding Pass Organizer =====");
            System.out.println("1. Add passenger");
            System.out.println("2. Generate boarding pass");
            System.out.println("3. Board next passenger");
            System.out.println("4. Search passenger by Ticket ID");
            System.out.println("5. Display all passengers");
            System.out.println("6. Sort by name");
            System.out.println("7. Sort by Ticket ID");
            System.out.println("8. Save records");
            System.out.println("9. Load records");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                choice = -1; // not a number
            }

            switch (choice) {
                case 1:
                    System.out.print("Ticket ID: ");
                    String ticketId = input.nextLine();
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Seat: ");
                    String seat = input.nextLine();
                    System.out.print("Is VIP? (yes/no): ");
                    boolean vip = input.nextLine().equalsIgnoreCase("yes");

                    Passenger newPassenger = new Passenger(ticketId, name, seat, vip);
                    manager.addPassenger(newPassenger);
                    queue.addPassenger(newPassenger);
                    System.out.println("Passenger added.");
                    break;

                case 2:
                    System.out.print("Enter Ticket ID: ");
                    Passenger found = manager.searchByTicketId(input.nextLine());
                    if (found == null) {
                        System.out.println("Passenger not found.");
                    } else {
                        printBoardingPass(found);
                    }
                    break;

                case 3:
                    Passenger next = queue.boardNext();
                    if (next == null) {
                        System.out.println("No passengers waiting.");
                    } else {
                        System.out.println("Now boarding: " + next.getName()
                                + " (" + (next.isVip() ? "VIP" : "Regular") + ")");
                    }
                    break;

                case 4:
                    System.out.print("Enter Ticket ID: ");
                    Passenger result = manager.searchByTicketId(input.nextLine());
                    if (result == null) {
                        System.out.println("Passenger not found.");
                    } else {
                        System.out.println(result);
                    }
                    break;

                case 5:
                    manager.displayAll();
                    break;

                case 6:
                    manager.sortByName();
                    break;

                case 7:
                    manager.sortByTicketId();
                    break;

                case 8:
                    try {
                        FileHandler.save(manager.getPassengers());
                    } catch (IOException e) {
                        System.out.println("Could not save: " + e.getMessage());
                    }
                    break;

                case 9:
                    try {
                        ArrayList<Passenger> loaded = FileHandler.load();
                        for (Passenger p : loaded) {
                            manager.addPassenger(p);
                            queue.addPassenger(p);
                        }
                        System.out.println("Loaded " + loaded.size() + " passengers.");
                    } catch (IOException e) {
                        System.out.println("Could not load: " + e.getMessage());
                    }
                    break;

                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        input.close();
    }

    // Prints a simple boarding pass for one passenger
    private static void printBoardingPass(Passenger p) {
        System.out.println("\n----------- BOARDING PASS -----------");
        System.out.println("Ticket ID : " + p.getTicketId());
        System.out.println("Name      : " + p.getName());
        System.out.println("Seat      : " + p.getSeat());
        System.out.println("Type      : " + (p.isVip() ? "VIP" : "Regular"));
        System.out.println("-------------------------------------");
    }
}