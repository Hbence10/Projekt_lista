package project_euler;

import java.util.*;
import javax.swing.*;

public class DistinctPrimesFactors {

    public static void main(String[] args) {
        ArrayList<Integer> primek = new ArrayList<Integer>();
        ArrayList<Integer> fourDivisor = new ArrayList<Integer>();

        primek.add(2);
        primek.add(3);
        primek.add(5);
        primek.add(7);

        for (int i = 0; i < 100; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                primek.add(i);
            }
        }

        primek.remove(primek.indexOf(1));

        for (int i = 100; i < 1000000; i++) {
            ArrayList<Boolean> prime = new ArrayList<Boolean>();
            for (int j : primek) {
                prime.add(i % j == 0);
            }
            if (!(prime.contains(true))) {
                primek.add(i);
            }
        }

        for (int i = 5; i <= 1000000; i++) {
            int number = i;
            int numberForDivide = i;
            List<Integer> lesserPrimes = primek.stream().filter(n -> (n < number)).toList();
            HashSet<Integer> primeDivisors = new HashSet<Integer>();

            for (int j = lesserPrimes.size() - 1; j >= 0; j--) {

                if (numberForDivide % lesserPrimes.get(j) == 0) {
                    boolean check = numberForDivide % lesserPrimes.get(j) == 0;
                    while (check) {
                        primeDivisors.add(lesserPrimes.get(j));
                        numberForDivide /= lesserPrimes.get(j);
                        check = numberForDivide % lesserPrimes.get(j) == 0;
                    }
                }
            }
            if (primeDivisors.size() == 4) {
                fourDivisor.add(i);
            }
        }

        for (int i = 0; i <= fourDivisor.size(); i++) {
            try {
                List<Integer> fourPairs = fourDivisor.subList(i, i + 4);
                if(fourPairs.get(3) - fourPairs.get(2) == 1 && fourPairs.get(2) - fourPairs.get(1) == 1 && fourPairs.get(1) - fourPairs.get(0) == 1){
                    System.out.println(fourPairs);
                }
                
            } catch (Exception e) {
            }
        }
    }
}
