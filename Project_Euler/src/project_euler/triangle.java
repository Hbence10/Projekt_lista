package project_euler;

import java.util.*;
import java.awt.*;
import java.io.File;
import javax.swing.*;

public class triangle {

    public static void main(String[] args) {
        ArrayList<Integer> number = new ArrayList<>();
        try {
            File triangle = new File("src\\triangle.txt");
            Scanner reader = new Scanner(triangle);
            while (reader.hasNextLine()) {
                String[] splitted = reader.nextLine().split(" ");
                number.add(Integer.valueOf(splitted[0]));
            }
        } catch (Exception e) {
        }

        int result = 0;
       
        for(int i : number){
            result += i;
        }
        
        System.out.println(result);
    }
}
