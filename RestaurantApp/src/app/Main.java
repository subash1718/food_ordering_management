package app;

import model.*;
import service.RestaurantService;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 🌍 Language selection
        System.out.println("Choose Language: 1. English 2. French");
        int langChoice = scanner.nextInt();

        Locale locale = (langChoice == 2) ? new Locale("fr") : new Locale("en");
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        RestaurantService service = new RestaurantService();

        System.out.println("=================================");
        System.out.println(bundle.getString("welcome"));
        System.out.println("=================================");

        boolean running = true;

        while (running) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. View Full Menu");
            System.out.println("2. View Veg Items");
            System.out.println("3. Sort by Price");
            System.out.println("4. Group by Category");
            System.out.println("5. Process Orders (Concurrency)");
            System.out.println("6. Save Menu to File");
            System.out.println("7. Show Date & Time");
            System.out.println("8. Add New Menu Item");
            System.out.println("9. Show Cheapest Item");
            System.out.println("10. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1 -> service.getMenu().forEach(System.out::println);

                case 2 -> service.filterMenu(item -> item.category() == Category.VEG)
                        .forEach(System.out::println);

                case 3 -> service.sortByPrice().forEach(System.out::println);

                case 4 -> System.out.println(service.groupByCategory());

                case 5 -> service.processOrdersConcurrently();

                case 6 -> service.saveMenuToFile();

                case 7 -> System.out.println(LocalDateTime.now());

                // 🔥 ADD ITEM
                case 8 -> {
                    scanner.nextLine(); // clear buffer

                    System.out.print("Enter item name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter category (1. VEG 2. NON_VEG): ");
                    int cat = scanner.nextInt();

                    Category category = (cat == 1) ? Category.VEG : Category.NON_VEG;

                    service.addMenuItem(new MenuItem(name, price, category));
                }

                // 🔥 CHEAPEST ITEM
                case 9 -> {
                    System.out.println("Cheapest Item:");
                    System.out.println(service.findCheapestItem().orElse(null));
                }

                case 10 -> {
                    System.out.println("Exiting...");
                    running = false;
                }

                default -> System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }
}