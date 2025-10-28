package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class largest_palindrome {

    public static boolean palindromeChecker(int number) {
        String textNumber = String.valueOf(number);
        String reverse = "";

        for (int i = textNumber.length() - 1; i >= 0; i--) {
            reverse += textNumber.charAt(i);
        }

        return textNumber.equals(reverse);
    }

    public static void main(String[] args) {
        ArrayList<Integer> palindromes = new ArrayList<Integer>();
        for (int i = 100; i < 1000; i++) {
            for (int j = 100; j < 1000; j++) {
                int number = i * j;
                if (palindromeChecker(number)) {
                    palindromes.add(number);
                }
            }
        }

       Collections.sort(palindromes);
        System.out.println(palindromes.get(palindromes.size() -1));
    }
}
