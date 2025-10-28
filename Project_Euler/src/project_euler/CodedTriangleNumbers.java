package project_euler;

import java.util.*;
import java.awt.*;
import java.io.File;
import javax.swing.*;

public class CodedTriangleNumbers {

    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<String>();
        ArrayList<Character> alphabet = new ArrayList<Character>(Arrays.asList(' '));
        ArrayList<Integer> triangleNumbers = new ArrayList<Integer>(Arrays.asList(0));

        int counter = 1;

        while (!triangleNumbers.contains(210)) {
            double tNumber = 0.5 * counter * (counter + 1);
            String textNumber = String.valueOf(tNumber).replace(".0", "");
            triangleNumbers.add(Integer.valueOf(textNumber));
            
            counter++;
        }

        for (char i = 'a'; i <= 'z'; i++) {
            alphabet.add(i);
        }

        try {
            File txt = new File("src\\words.txt");
            Scanner reader = new Scanner(txt);

            while (reader.hasNextLine()) {
                String[] splitted = reader.nextLine().split(",");
                for (int i = 0; i < splitted.length; i++) {
                    words.add(splitted[i].replace("\"", ""));
                }
            }
        } catch (Exception e) {
            System.out.println("hiba");
        }

        int counter2 = 0;

        for (int i = 0; i < words.size(); i++) {
            int sum = 0;
            for (int j = 0; j < words.get(i).length(); j++) {
                sum += alphabet.indexOf(words.get(i).toLowerCase().charAt(j));
            }
            if(triangleNumbers.contains(sum)){
                counter2++;
                System.out.println(sum);
            }
        }

        System.out.println(triangleNumbers);
        System.out.println(counter2);
    }
}
