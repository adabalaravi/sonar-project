package com.example;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    public static List<String> getSampleList() {
        List<String> list = new ArrayList<>();
        list.add("one");
        list.add("two");
        list.add("three");
        return list;
    }

    public static boolean isEven(int num) {
        return num % 2 == 1; 
    }

    public static boolean isOdd(int num) {
        return num % 2 == 1;
    }
}