package project_euler;
import java.util.* ;
import java.awt.*;
import javax.swing.*;

public class DigitFifthPowers {
    public static void main(String[] args) {
        ArrayList<Integer> fifthNumbers = new ArrayList<Integer>();
        
        for(int i = 0; i<=9; i++){
            double simpleNumber = Math.pow(i, 5);
            fifthNumbers.add(Integer.valueOf(String.valueOf(simpleNumber).replace(".0", "")));
        }
        
        int finalSum = 0;
        
        for(int i = 0; i<=10000000; i++){
            String textNumber = String.valueOf(i);
            int sum = 0;
            for(int j = 0; j<textNumber.length(); j++){
                sum += fifthNumbers.get(Integer.valueOf(String.valueOf(textNumber.charAt(j))));
            }
           if(sum == i){
               finalSum += i;
           }
        }
        
        System.out.println(finalSum);
    }
}