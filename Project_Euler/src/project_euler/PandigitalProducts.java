package project_euler;

import java.util.*;

import javax.swing.*;

public class PandigitalProducts {

    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<Integer>();
        for (int i = 1; i < 10000; i++) {
            for (int j = 1; j < 10000; j++) {
                HashSet<String> pNumber = new HashSet<String>();
                String numberText = "" + i + j + (i * j);
                if (numberText.length() == 9 && !numberText.contains("0")) {
                    for (String k : numberText.split("")) {
                        pNumber.add(k);
                    }
                }
                if (pNumber.size() == 9) {
                    numbers.add(i * j);
                }
            }
        }
        int sum = 0;
        for (Integer i : numbers) {
            sum += i;
        }
        System.out.println(sum);
    }
}
