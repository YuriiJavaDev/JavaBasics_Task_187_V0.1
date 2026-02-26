package com.yurii.pavlenko;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Task assistant simulation demonstrating dynamic input and reverse list traversal.
 */
public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> taskList = new ArrayList<>();

        System.out.println("Enter tasks (empty line to finish):");

        // Continuously read tasks until an empty string is entered
        while (true) {
            String input = scanner.nextLine();

            // Exit the loop if the input is empty
            if (input.isEmpty()) {
                break;
            }

            taskList.add(input);
        }

        System.out.println("\nYour tasks in reverse order:");

        // Iterate through the list from the last index to the first
        for (int i = taskList.size() - 1; i >= 0; i--) {
            System.out.println(taskList.get(i));
        }

        scanner.close();
    }
}