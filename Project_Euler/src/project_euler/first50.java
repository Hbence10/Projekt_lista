package project_euler;
import java.util.* ;
import java.awt.*;
import java.io.File;
import java.math.BigInteger;
import javax.swing.*;

public class first50 {
    public static void main(String[] args) {
        ArrayList<String> numbers = new ArrayList<String>();
        
        try {
            File txt = new File("src\\numbers.txt");
            Scanner reader = new Scanner(txt);
            while(reader.hasNextLine()){
                numbers.add(reader.nextLine());
            }
        } catch (Exception e) {
            System.out.println("hiba");
        }
        
        BigInteger  number = new BigInteger("0");
        
        for(String i : numbers){
           number = number.add(new BigInteger(i));
        }
        
        System.out.println(number.toString().substring(0, 10));
    }
}