
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {

    public static void main(String[] args) {

        LinkedList<String> busStops = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add bus stop at beginning");
            System.out.println("2. Add bus stop at end");
            System.out.println("3. Add bus stop at specified position");
            System.out.println("4. Remove bus stop by name");
            System.out.println("5. Remove bus stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display all bus stops");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop name: ");
                    String first = sc.nextLine();

                    busStops.addFirst(first);
                    System.out.println("Bus stop added at the beginning successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    String last = sc.nextLine();

                    busStops.addLast(last);
                    System.out.println("Bus stop added at the end successfully.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    String stop = sc.nextLine();

                    System.out.print("Enter position (0 to " + busStops.size() + "): ");
                    int pos = sc.nextInt();

                    if (pos >= 0 && pos <= busStops.size()) {
                        busStops.add(pos, stop);
                        System.out.println("Bus stop added successfully at position " + pos);
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String removeName = sc.nextLine();

                    if (busStops.remove(removeName)) {
                        System.out.println("Bus stop deleted successfully.");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0 to " + (busStops.size() - 1) + "): ");
                    int removePos = sc.nextInt();

                    if (removePos >= 0 && removePos < busStops.size()) {
                        String removed = busStops.remove(removePos);
                        System.out.println(removed + " deleted successfully.");
                    } else {
                        System.out.println("Invalid position! Bus stop not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchName = sc.nextLine();

                    int index = busStops.indexOf(searchName);

                    if (index != -1) {
                        System.out.println(searchName + " found at position " + index);
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 7:
                    if (busStops.isEmpty()) {
                        System.out.println("No bus stops available in the route.");
                    } else {
                        System.out.println("\nComplete Bus Route:");

                        for (int i = 0; i < busStops.size(); i++) {
                            System.out.println((i + 1) + ". " + busStops.get(i));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
