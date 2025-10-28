package project_euler;
import java.util.* ;
import java.awt.*;
import java.math.BigInteger;
import javax.swing.*;

public class powerDigitSum {
    public static void main(String[] args) {
        BigInteger two = new BigInteger("2");
        String finalNumber = two.pow(1000).toString();
        String[] split = finalNumber.split("");
        int sum = 0;
        for(String i : split){
            sum += Integer.valueOf(i);
        }
        System.out.println(sum);
    }
}