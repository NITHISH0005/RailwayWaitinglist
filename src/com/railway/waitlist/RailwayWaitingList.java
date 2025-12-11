import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RailwayWaitingListSimple {
    private static class Passenger {
        final int id;
        final String name;
        Passenger(int id, String name) { this.id = id; this.name = name; }
        @Override public String toString() { return id + ":" + name; }
    }

    private final Queue<Passenger> waitlist = new LinkedList<>();
    private int nextId = 1001;

    private void add(String name) {
        Passenger p = new Passenger(nextId++, name);
        waitlist.add(p);
        System.out.println("Added -> " + p);
    }

    private void cancel(int id) {
        boolean removed = waitlist.removeIf(p -> p.id == id);
        System.out.println(removed ? "Cancelled -> " + id : "No passenger with id " + id);
    }

    private void confirmNext() {
        Passenger p = waitlist.poll();
        System.out.println(p == null ? "No one to confirm." : "Confirmed -> " + p);
    }

    private void view() {
        if (waitlist.isEmpty()) {
            System.out.println("Waitlist empty.");
            return;
        }
        System.out.print("Waitlist: ");
        String sep = "";
        for (Passenger p : waitlist) {
            System.out.print(sep + p);
            sep = " | ";
        }
        System.out.println();
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        // seed
        add("Alice"); add("Bob"); add("Charlie");

        while (true) {
            System.out.println("\n1:Add  2:View  3:Confirm  4:Cancel  5:Exit");
            System.out.print("choice: ");
            String c = sc.nextLine().trim();
            if (c.equals("1")) {
                System.out.print("name: ");
                String name = sc.nextLine().trim();
                if (!name.isEmpty()) add(name);
                else System.out.println("Name empty.");
            } else if (c.equals("2")) {
                view();
            } else if (c.equals("3")) {
                confirmNext();
            } else if (c.equals("4")) {
                System.out.print("id: ");
                try {
                    int id = Integer.parseInt(sc.nextLine().trim());
                    cancel(id);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid id.");
                }
            } else if (c.equals("5")) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    public static void main(String[] args) {
        new RailwayWaitingList().run();
    }
}
