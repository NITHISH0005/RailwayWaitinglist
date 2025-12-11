import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Iterator;

public class RailwayWaitingLists {
    // Simple passenger record
    static class Passenger {
        private final int id;    // unique id / PNR-like
        private final String name;

        Passenger(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() { return id; }
        public String getName() { return name; }

        @Override
        public String toString() {
            return "Passenger{id=" + id + ", name='" + name + "'}";
        }
    }

    // Queue to hold waiting list passengers
    private final Queue<Passenger> waitlist = new LinkedList<>();
    private int nextId = 1001; // starting PNR/id (arbitrary)

    // Add a passenger to the waiting list
    public void addPassenger(String name) {
        Passenger p = new Passenger(nextId++, name);
        waitlist.add(p);
        System.out.println("Added to waitlist: " + p);
    }

    // Confirm next passenger (dequeue)
    public void confirmNextPassenger() {
        Passenger p = waitlist.poll();
        if (p == null) {
            System.out.println("No passengers in the waitlist to confirm.");
        } else {
            System.out.println("Confirmed (seat allocated) to: " + p);
        }
    }

    // View the entire waitlist
    public void viewWaitlist() {
        if (waitlist.isEmpty()) {
            System.out.println("Waitlist is empty.");
            return;
        }
        System.out.println("Current waitlist (front -> rear):");
        for (Passenger p : waitlist) {
            System.out.println("  " + p);
        }
    }

    // Cancel a passenger by id
    public void cancelById(int id) {
        if (waitlist.isEmpty()) {
            System.out.println("Waitlist is empty. Nothing to cancel.");
            return;
        }
        Iterator<Passenger> it = waitlist.iterator();
        boolean found = false;
        while (it.hasNext()) {
            Passenger p = it.next();
            if (p.getId() == id) {
                it.remove();
                System.out.println("Cancelled reservation for: " + p);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No passenger with id " + id + " found in waitlist.");
        }
    }

    // Peek next passenger
    public void peekNext() {
        Passenger p = waitlist.peek();
        if (p == null) {
            System.out.println("Waitlist is empty.");
        } else {
            System.out.println("Next to be confirmed: " + p);
        }
    }

    // Simple console menu
    private void runConsole() {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n---- Railway Waitlist Menu ----");
            System.out.println("1. Add passenger to waitlist");
            System.out.println("2. View waitlist");
            System.out.println("3. Confirm next passenger (seat available)");
            System.out.println("4. Cancel passenger by id");
            System.out.println("5. Peek next passenger");
            System.out.println("6. Exit");
            System.out.print("Choose (1-6): ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Enter passenger name: ");
                    String name = sc.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                    } else {
                        addPassenger(name);
                    }
                    break;
                case "2":
                    viewWaitlist();
                    break;
                case "3":
                    confirmNextPassenger();
                    break;
                case "4":
                    System.out.print("Enter passenger id to cancel: ");
                    String idStr = sc.nextLine().trim();
                    try {
                        int id = Integer.parseInt(idStr);
                        cancelById(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid id. Please enter a number.");
                    }
                    break;
                case "5":
                    peekNext();
                    break;
                case "6":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1-6.");
            }
        }
        sc.close();
    }

    public static void main(String[] args) {
    	RailwayWaitingLists app = new RailwayWaitingLists();

        // Add a couple of seed passengers (optional)
        app.addPassenger("Alice");
        app.addPassenger("Bob");
        app.addPassenger("Charlie");

        // Start interactive console
        app.runConsole();
    }
}
