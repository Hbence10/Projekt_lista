package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class ChampernownesConstant {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        ArrayList<Integer> endNumbers = new ArrayList<Integer>(Arrays.asList(1, 10, 100, 1000, 10000, 100000, 1000000));

        for (int i = 0; i < endNumbers.size(); i++) {
            String eachNumber = "";
            for (int j = 1; j <= endNumbers.get(i); j++) {
                eachNumber += j;
            }
            numbers.add(Integer.valueOf(String.valueOf(eachNumber.charAt(endNumbers.get(i) - 1))));
            System.out.println(endNumbers.get(i));
        }
        
        int sum = 1;
        for(int i : numbers){
            sum *= i;
            System.out.println(i);
        }
        System.out.println(sum);
    }
}
