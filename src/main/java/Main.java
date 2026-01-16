package main.java;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> shoppingList = new ArrayList<>();
        Set<String> shoppingSet = new HashSet<>();

        System.out.println("Enter shopping items (type 'done' to stop):");

        while (true) {
            String item = sc.nextLine();

            if (item.equalsIgnoreCase("done")) {
                break;
            }

            shoppingList.add(item);
            shoppingSet.add(item);
        }

        System.out.println("\nUsing List (keeps order and duplicates):");
        for (String item : shoppingList) {
            System.out.println(item);
        }

        System.out.println("\nUsing Set (keeps only unique values):");
        for (String item : shoppingSet) {
            System.out.println(item);
        }
    }
}
