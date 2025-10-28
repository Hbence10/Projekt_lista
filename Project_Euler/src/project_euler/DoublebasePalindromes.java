package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class DoublebasePalindromes {

    public static String binaryConverter(int number) {
        String binaryNumber = "";
        ArrayList<String> numbers = new ArrayList<String>();
        
        while (number != 0) {
            numbers.add(0,String.valueOf(number % 2));
            number /= 2;
        }
        
        for(String i : numbers){
            binaryNumber += i;
        }

        return binaryNumber;
    }

    public static boolean palindromeChecker(String number) {
        String reverseNumber = "";
        for(int i = number.length() -1; i>=0; i--){
            reverseNumber += number.charAt(i);
        }
        
        return number.equals(reverseNumber);
    }

    public static void main(String[] args) {
        int sum = 0;
        for(int i = 1; i<= 1000000; i++){
            if(palindromeChecker(String.valueOf(i)) && palindromeChecker(binaryConverter(i))){
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
