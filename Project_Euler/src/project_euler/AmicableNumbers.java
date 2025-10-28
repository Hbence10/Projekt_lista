package project_euler;

import java.util.*;
import javax.swing.*;

public class AmicableNumbers {

    public static void main(String[] args) {
        HashSet<Integer> aNumbers = new HashSet<Integer>();
        int sum = 0;

        for (int i = 5; i < 10000; i++) {
            int originalNumber = i;
            int divisorsSum = 0;
            int divisorsSum2 = 0;

            for (int j = 1; j < originalNumber; j++) {
                if (originalNumber % j == 0) {
                    divisorsSum += j;
                }
            }

            for (int j = 1; j < divisorsSum; j++) {
                if (divisorsSum % j == 0) {
                    divisorsSum2 += j;
                }
            }

            if (originalNumber == divisorsSum2 && originalNumber != divisorsSum) {
                System.out.println(originalNumber + ", " + divisorsSum);
                aNumbers.add(originalNumber);
                aNumbers.add(divisorsSum);
            }
        }

        for (int i : aNumbers) {
            sum += i;
        }
        
        System.out.println(sum);
    }
}
