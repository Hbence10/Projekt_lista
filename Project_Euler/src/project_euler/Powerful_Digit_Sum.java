package project_euler;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;

public class Powerful_Digit_Sum {

    public static void main(String[] args) {
        ArrayList<Integer> sums = new ArrayList<Integer>();
        ArrayList<String> numbersText = new ArrayList<String>();

        for(int a = 0; a<100; a++){
            for (int b = 0; b<100; b++){
                BigInteger number = new BigInteger(String.valueOf(a));
                numbersText.add(number.pow(b).toString());
            }
        }

        for(int i = 0; i < numbersText.size(); i++){
            String numberText = numbersText.get(i);
            int sum = 0;

            for (int j = 0; j < numberText.length(); j++){
                sum += Integer.valueOf(String.valueOf(numberText.charAt(j)));
            }

            sums.add(sum);
        }

        System.out.println(Collections.max(sums));
    }
}
