package service;

import model.*;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class RestaurantService {

    private List<MenuItem> menu = new ArrayList<>();

    public RestaurantService() {
        menu.add(new MenuItem("Pizza", 12.5, Category.VEG));
        menu.add(new MenuItem("Burger", 10.0, Category.NON_VEG));
        menu.add(new MenuItem("Pasta", 8.0, Category.VEG));
        menu.add(new MenuItem("Chicken Wings", 15.0, Category.NON_VEG));
    }

    // ✅ Filter using Predicate (Lambda)
    public List<MenuItem> filterMenu(Predicate<MenuItem> condition) {
        return menu.stream()
                .filter(condition)
                .toList();
    }

    // ✅ Sorting
    public List<MenuItem> sortByPrice() {
        return menu.stream()
                .sorted(Comparator.comparing(MenuItem::price))
                .toList();
    }
    public void addMenuItem(MenuItem item) {
        menu.add(item);
        System.out.println("Item added successfully!");
    }

    // ✅ Grouping
    public Map<Category, List<MenuItem>> groupByCategory() {
        return menu.stream()
                .collect(Collectors.groupingBy(MenuItem::category));
    }

    // ✅ Partitioning
    public Map<Boolean, List<MenuItem>> partitionVegNonVeg() {
        return menu.stream()
                .collect(Collectors.partitioningBy(item -> item.category() == Category.VEG));
    }

    // ✅ Terminal operations
    public Optional<MenuItem> findCheapestItem() {
        return menu.stream().min(Comparator.comparing(MenuItem::price));
    }

    public long countItems() {
        return menu.stream().count();
    }

    public boolean allVeg() {
        return menu.stream().allMatch(item -> item.category() == Category.VEG);
    }

    public Optional<MenuItem> findFirstItem() {
        return menu.stream().findFirst();
    }

    // ✅ Concurrency (ExecutorService)
    public void processOrdersConcurrently() {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Callable<String>> tasks = List.of(
                () -> "Processing Order 1 by " + Thread.currentThread().getName(),
                () -> "Processing Order 2 by " + Thread.currentThread().getName(),
                () -> "Processing Order 3 by " + Thread.currentThread().getName()
        );

        try {
            List<Future<String>> results = executor.invokeAll(tasks);

            for (Future<String> result : results) {
                System.out.println(result.get());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }

    // ✅ NIO2 - Save Menu to File
    public void saveMenuToFile() {
        Path path = Paths.get("menu.txt");

        List<String> data = menu.stream()
                .map(MenuItem::toString)
                .toList();

        try {
            Files.write(path, data);
            System.out.println("Menu saved to file successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Getter
    public List<MenuItem> getMenu() {
        return menu;
    }
}