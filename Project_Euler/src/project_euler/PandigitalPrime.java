package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class PandigitalPrime {

    public static void checkPandigital(int i) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        
        for (String j : String.valueOf(i).split("")) {
            if(!numbers.contains(Integer.valueOf(j))){
                numbers.add(Integer.valueOf(j));
            }
        }
       
        Collections.sort(numbers);
        
        if (numbers.size() == String.valueOf(i).length() && !numbers.contains((0)) && numbers.get(numbers.size()-1) == String.valueOf(i).length()) {
            System.out.println(i);
        }
        
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> primek = new ArrayList<Integer>();
        primek.add(0, 2);
        primek.add(0, 3);
        primek.add(0, 5);
        primek.add(0, 7);
        
        long szam = 600851475143L;
        
        for (int i = 0; i < 100; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                primek.add(0, i);
            }
        }
        
        primek.remove(primek.indexOf(1));
        
        for (int i = 100; i < 1000000000; i++) {
            ArrayList<Boolean> prime = new ArrayList<Boolean>();
            for (int j : primek) {
                prime.add(i % j == 0);
            }
            if (!(prime.contains(true))) {
                primek.add(0, i);
                checkPandigital(i);
            }

//            System.out.println(i);
        }
        
        System.out.println(primek);
        
    }
}
