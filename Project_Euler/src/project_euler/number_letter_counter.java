package project_euler;

import java.util.*;

public class number_letter_counter {

    static ArrayList<String> basic = new ArrayList<String>(Arrays.asList("one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"));
    static ArrayList<String> eachTen = new ArrayList<String>(Arrays.asList("twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"));

    public static String twoLength(String number) {
        String newWord = "";
        newWord += eachTen.get(Integer.valueOf(String.valueOf(number.charAt(0))) - 2);
        if (number.charAt(1) == '0') {
            return newWord;
        } else {
            newWord += basic.get(Integer.valueOf(String.valueOf(number.charAt(1))) - 1);
            return newWord;
        }
    }

    public static String threeLength(String number) {
        String newWord = "";

        newWord += basic.get(Integer.valueOf(String.valueOf(number.charAt(0))) - 1) + "hundred";

        if (number.charAt(1) == '0' && number.charAt(2) == '0') { //kerek 100
            return newWord;
        } else if (number.charAt(1) == '0' && number.charAt(2) != '0') { //ha adott szaz + 10 alatt van
            newWord += "and";
            newWord += basic.get(Integer.valueOf(String.valueOf(number.charAt(2))) - 1);
            return newWord;
        } else if (number.charAt(1) == '1' && number.charAt(2) != '0') { //ha adott szaz tizen x
            newWord += "and";
            newWord += basic.get(Integer.valueOf(number.substring(1)) - 1);
            return newWord;
        } else if (number.charAt(1) != '0' && number.charAt(2) == '0' && number.charAt(1) != '1') {
            newWord += "and";
            newWord += eachTen.get(Integer.valueOf(String.valueOf(number.charAt(1))) - 2);
            return newWord;
        } else if (number.charAt(1) == '1' && number.charAt(2) == '0') {
             newWord += "and";
            newWord += "ten";
            return newWord;
        } else {
            newWord += "and";
            newWord += eachTen.get(Integer.valueOf(String.valueOf(number.charAt(1))) - 2);
            newWord += basic.get(Integer.valueOf(String.valueOf(number.charAt(2))) - 1);
            return newWord;
        }

    }

    public static void main(String[] args) {

        ArrayList<String> wordNumbers = new ArrayList<String>();

        for (int i = 1; i <= 1000; i++) {
            String largeNumber = "";

            if (i <= 19) {
                wordNumbers.add(basic.get(i - 1));
            } else {
                largeNumber = String.valueOf(i);
            }

            if (largeNumber.length() == 2) {
                wordNumbers.add(twoLength(largeNumber));
            } else if (largeNumber.length() == 3) {
                wordNumbers.add(threeLength(largeNumber));
            } else if (i == 1000) {
                wordNumbers.add("onethousand");
            }
        }

        int sum = 0;
        for (String i : wordNumbers) {
            System.out.println(i);
            sum += i.length();
        }
        System.out.println(sum);
        System.out.println(threeLength("127"));
    }
}
