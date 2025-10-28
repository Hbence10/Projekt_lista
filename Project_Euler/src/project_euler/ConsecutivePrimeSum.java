package project_euler;

import java.util.*;
import javax.swing.*;

public class ConsecutivePrimeSum {

    public static void main(String[] args) {
        ArrayList<Integer> primek = new ArrayList<Integer>();
        ArrayList<Integer> counterList = new ArrayList<Integer>();
        ArrayList<Integer> matchedNumbers = new ArrayList<Integer>();
        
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

            if (primek.size() == 1000000) {
                break;
            }
        }

        for (int i = 0; i < primek.size(); i++) {
            int startIndex = 0;
            int counter = 0;
            int sum = 0;

            wLoop:
            while (startIndex < i) {
                List<Integer> partList = primek.subList(startIndex, i);
                fLoop : for (int j : partList) {
                    sum += j;
                    counter += 1;

                    if (sum == primek.get(i)) {
//                        System.out.println("hozza illo sublist: " + partList);
//                        System.out.println("megtalalva: " + primek.get(i));
//                        System.out.println("counter: " + counter);
                        matchedNumbers.add(primek.get(i));
                        counterList.add(counter);
                        break wLoop;
                    }
                    
                    if(sum > primek.get(i)){
                        break fLoop;
                    }
                }
                
//                System.out.println("partList: "+partList);
//                System.out.println("szam: " + primek.get(i));

                sum = 0;
                counter = 0;
                startIndex += 1;
            }
        }
        
        System.out.println(matchedNumbers.get(counterList.indexOf(Collections.max(counterList))));
    }
}
