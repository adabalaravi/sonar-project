package com.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int a = scanner.nextInt();

        System.out.println("Enter second number: ");
        int b = scanner.nextInt();

        Calculator calc = new Calculator();
        int result = calc.divide(a, b); 

        System.out.println("Division result: " + result);

        UserService userService = new UserService();
        boolean login = userService.login("admin", "admin123");

        System.out.println("Login status: " + login);

        scanner.close();
    }
}