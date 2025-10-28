package project_euler;
import java.util.* ;
import java.awt.*;
import javax.swing.*;

public class DigitFactorials {
    public static boolean  checkEquals(ArrayList<Integer> factorials, String number){
        int sum = 0;
        
        for(int i = 0; i< number.length(); i++){
            sum += factorials.get(Integer.valueOf(String.valueOf(number.charAt(i))));
        }
        
        return sum == Integer.valueOf(number);
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> factorials = new ArrayList<Integer>();
        for(int i = 0; i<=9; i++){
            int factorial = 1;
            for (int j = 1; j<=i; j++){
                factorial *= j;
            }
           factorials.add(factorial);
        }
        
       int sum = 0;
        
        for(int i = 0; i< 10000000; i++){
            if(checkEquals(factorials, String.valueOf(i)) && (i != 1 || i != 2)){
                sum += i;
            }
        }
        System.out.println(sum);
    }
}