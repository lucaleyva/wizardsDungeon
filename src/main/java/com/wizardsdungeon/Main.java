package com.wizardsdungeon;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Wizard's Dungeon!");
    }
    public static int add(int a, int b) {
        return a + b;
    }

    public static String reverseRunes(String input) {
        String[] inputArray = input.split(" ");
        List<String> outputArray = new ArrayList();
        for (int i = 0; i < inputArray.length; i++) {
            outputArray.add(reverseString(inputArray[i]));
        }
        String output = String.join(" ", outputArray);
        return output;
    }

    private static String reverseString(String input) {
        return new StringBuffer(input).reverse().toString();
    }
}
