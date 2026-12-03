package com.calculator;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    // First block (20+ statements / >100 tokens)
    public int calculateComplexBatchOne(int x, int y) {
        int total = 0;
        int stepOne = x + y;
        int stepTwo = x - y;
        int stepThree = x * y;
        if (stepOne > 10) {
            total += stepOne;
            System.out.println("Step one added: " + stepOne);
        }
        if (stepTwo > 5) {
            total += stepTwo;
            System.out.println("Step two added: " + stepTwo);
        }
        if (stepThree > 20) {
            total += stepThree;
            System.out.println("Step three added: " + stepThree);
        }
        for (int i = 0; i < 5; i++) {
            total += i * 2;
            System.out.println("Loop iteration: " + i + " total: " + total);
        }
        return total;
    }

    // Exact duplicate block to trigger SonarQube Duplications
    public int calculateComplexBatchTwo(int x, int y) {
        int total = 0;
        int stepOne = x + y;
        int stepTwo = x - y;
        int stepThree = x * y;
        if (stepOne > 10) {
            total += stepOne;
            System.out.println("Step one added: " + stepOne);
        }
        if (stepTwo > 5) {
            total += stepTwo;
            System.out.println("Step two added: " + stepTwo);
        }
        if (stepThree > 20) {
            total += stepThree;
            System.out.println("Step three added: " + stepThree);
        }
        for (int i = 0; i < 5; i++) {
            total += i * 2;
            System.out.println("Loop iteration: " + i + " total: " + total);
        }
        return total;
    }
}
