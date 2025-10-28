package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class longest_collatz {

    public static void main(String[] args) {
        ArrayList<Integer> collection = new ArrayList<Integer>();

        for (int i = 1; i <= 1000000; i++) {
            ArrayList<Integer> eachnumber = new ArrayList<Integer>();
            System.out.println(i);
            long number = i;
            loop:
            while (number != 1) {
                eachnumber.add(1);
                if (number == 1) {
                    break loop;
                }

                if (number % 2 == 0) {
                    number = number / 2;
                } else {
                    number = (3 * number) + 1;
                }

            }
            collection.add(eachnumber.size());
        }

        ArrayList<Integer> test = (ArrayList<Integer>) collection.clone();
        Collections.sort(collection);
        System.out.println(collection);
        System.out.println(test);
        System.out.println(test.indexOf(collection.get(collection.size()-1)));

    }
}
