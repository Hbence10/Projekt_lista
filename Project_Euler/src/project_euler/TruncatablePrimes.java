package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class TruncatablePrimes {

    public static void main(String[] args) {
        ArrayList<Integer> primek = new ArrayList<Integer>();
        primek.add(0, 2);
        primek.add(0, 3);
        primek.add(0, 5);
        primek.add(0, 7);

        for (int i = 0; i < 100; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                primek.add(0, i);
            }
        }

        primek.remove(primek.indexOf(1));

        for (int i = 100; i < 800000; i++) {
            ArrayList<Boolean> prime = new ArrayList<Boolean>();
            for (int j : primek) {
                prime.add(i % j == 0);
            }
            if (!(prime.contains(true))) {
                primek.add(0, i);
            }

            if (primek.size() == 800000) {
                break;
            }
        }
        
   
        
        ArrayList<String> testList = new ArrayList<String>();
        int sum = 0;

        for (int i = 0; i < primek.size(); i++) {
            String textPrim = String.valueOf(primek.get(i));
            ArrayList<Boolean> check = new ArrayList<Boolean>();
            for (int j = 0; j < textPrim.length(); j++) { // right to left
                check.add(primek.contains(Integer.valueOf(textPrim.substring(0, j + 1))));
            }


            for (int j = 0; j < textPrim.length(); j++) { // left to right
                check.add(primek.contains(Integer.valueOf(textPrim.substring(j))));
            }


            if (!check.contains(false)) {
                System.out.println(textPrim);
                sum += Integer.valueOf(textPrim);
            }
        }
        System.out.println(sum - 17);
    }
}
