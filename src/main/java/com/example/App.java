package com.example;

public class App {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: add|sub|mul|div <a> <b>");
            return;
        }
        double a = Double.parseDouble(args[1]);
        double b = Double.parseDouble(args[2]);
        double result = switch (args[0]) {
            case "add" -> a + b;
            case "sub" -> a - b;
            case "mul" -> a * b;
            case "div" -> b != 0 ? a / b : Double.NaN;
            default -> throw new IllegalArgumentException("Unknown operation: " + args[0]);
        };
        System.out.println("Result: " + result);
    }
}
