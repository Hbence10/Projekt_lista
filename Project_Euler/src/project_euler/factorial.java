package project_euler;
import java.util.* ;
import java.awt.*;
import java.math.BigInteger;
import javax.swing.*;

public class factorial {
    public static void main(String[] args) {
        BigInteger factorialNumber = new BigInteger("100");
        for(int i = 99; i>0; i--){
            factorialNumber = factorialNumber.multiply(BigInteger.valueOf(i));
            System.out.println(factorialNumber);
        }
        
        String textFactorial = factorialNumber.toString();
        int result = 0;
        for(int i = 0; i<textFactorial.length(); i++){
            result += Integer.valueOf(String.valueOf(textFactorial.charAt(i)));
        }
        System.out.println(result);
    }
}