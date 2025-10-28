package project_euler;

import java.util.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import javax.swing.*;

public class fibonacci {

    public static void main(String[] args) {
        ArrayList<Long> fibonacci = new ArrayList<Long>(Arrays.asList(1L, 1L));

        try {
            File txt = new File("txt");
            FileWriter asd = new FileWriter(txt);
            
            while (String.valueOf(fibonacci.get(fibonacci.size() - 1)).length() < 1000) {

                if (String.valueOf(fibonacci.get(fibonacci.size() - 1)).length() == 1000) {
                    System.out.println(String.valueOf(fibonacci.get(fibonacci.size() - 1)));
                    break;
                }
                long number = fibonacci.get(fibonacci.size() - 1) + fibonacci.get(fibonacci.size() - 2);
                asd.write(String.valueOf(number));
                fibonacci.add(number);
                System.out.println(number);
            }
           asd.close();
        } catch (Exception e) {
        }

        System.out.println(fibonacci);
    }
}
