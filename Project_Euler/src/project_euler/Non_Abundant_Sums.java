package project_euler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Non_Abundant_Sums {
    public static void main(String[] args) {
        ArrayList<Integer> abundantNumbers = new ArrayList<Integer>();
        ArrayList<Integer> sums = new ArrayList<Integer>();
        int nonAbundantSum = 0;

        for(int i = 1; i<28123; i++){
            ArrayList<Integer> dividers = new ArrayList<Integer>(Arrays.asList(1));
            int sum = 0;

            for(int j = 2; j<i; j++){
                if (i%j==0){
                    dividers.add(j);
                }
            }

            for(Integer j : dividers){
                sum += j;
            }

            if (sum > i){
                abundantNumbers.add(i);
            }
        }

        for(int i = 0; i<abundantNumbers.size(); i++){
            for(int j = i; j<abundantNumbers.size(); j++){
                sums.add(abundantNumbers.get(i) + abundantNumbers.get(j));
            }
        }

        for (int i = 0; i<28123; i++){
            if (!sums.contains(i)){
                nonAbundantSum += i;
            }
        }

        System.out.println(nonAbundantSum);
    }
}
