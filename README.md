# Interactive Task Assistant (JavaBasics_Task_187_V0.1)

## 📖 Description
This project simulates an interactive assistant that records user tasks until an empty input is received. It demonstrates how to dynamically populate an `ArrayList` using the `Scanner` class and how to iterate through a collection in reverse order (LIFO - Last In, First Out logic).

## 📋 Requirements Compliance
- **Input**: Use `Scanner` to read strings from the console.
- **Storage**: Add each non-empty string to an `ArrayList<String>`.
- **Termination**: Stop the input process when an empty string is entered.
- **Output**: Display all recorded tasks in reverse order (from last to first).
- **Goal**: Master dynamic input handling and manual index manipulation in lists.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The program uses a `while` loop to continuously prompt for input. The `isEmpty()` method checks for the termination condition. To display tasks in reverse, a standard `for` loop is used, starting from `list.size() - 1` down to `0`. This approach is more memory-efficient than reversing the actual list if only a one-time reverse display is needed.

## 📋 Expected result
```text
Enter tasks (empty line to finish):
Buy milk
Fix the door
Call mom

Your tasks in reverse order:
Call mom
Fix the door
Buy milk
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> taskList = new ArrayList<>();
        
        System.out.println("Enter tasks (empty line to finish):");
        while (true) {
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                break;
            }
            taskList.add(input);
        }

        System.out.println("\nYour tasks in reverse order:");
        for (int i = taskList.size() - 1; i >= 0; i--) {
            System.out.println(taskList.get(i));
        }
        scanner.close();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
