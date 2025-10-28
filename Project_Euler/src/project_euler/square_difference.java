package project_euler;
import java.util.* ;
import java.awt.*;
import javax.swing.*;

public class square_difference {
    public static void main(String[] args) {
        int allSquareSum = 0;
        int sumOfNormal = 0;
        
        for(int i = 1; i<=100; i++){
            allSquareSum += Math.pow(i, 2);
            sumOfNormal += i;
        }
        
        double sumOfNormalSquare = Math.pow(sumOfNormal, 2);
        
        int result = (int) (sumOfNormalSquare - allSquareSum);
        System.out.println("Result: " + result);
    }
}