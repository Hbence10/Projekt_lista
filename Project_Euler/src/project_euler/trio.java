package project_euler;

import java.util.*;
import java.awt.*;
import java.math.BigInteger;
import javax.swing.*;

public class trio {

    public static void main(String[] args) {
        ArrayList<BigInteger> tNumbers = new ArrayList<BigInteger>();
        ArrayList<BigInteger> pNumbers = new ArrayList<BigInteger>();
        ArrayList<BigInteger> hNumbers = new ArrayList<BigInteger>();

        for (int i = 1; i <= 500000; i++) {
//            int tNumber = i * (i + 1) / 2;
//            int pNumber = i * (3 * i - 1) / 2;
//            int hNumber = i * (2 * i - 1);
            BigInteger counter = new BigInteger(String.valueOf(i));
            BigInteger pNumberBrackets = new BigInteger("3").multiply(counter).subtract(new BigInteger("1"));
            BigInteger hNumberBrackets = new BigInteger("2").multiply(counter).subtract(new BigInteger("1"));

            BigInteger tNumber = new BigInteger(String.valueOf(i)).multiply(new BigInteger(String.valueOf(i)).add(new BigInteger("1"))).divide(new BigInteger("2"));
            BigInteger pNumber = counter.multiply(pNumberBrackets).divide(new BigInteger("2"));
            BigInteger hNumber = counter.multiply(hNumberBrackets);

//          
            tNumbers.add(tNumber);
            pNumbers.add(pNumber);
            hNumbers.add(hNumber);
        }

        for (int i = 0; i<tNumbers.size(); i++) {
            if(hNumbers.contains(tNumbers.get(i)) && pNumbers.contains(tNumbers.get(i))){
                System.out.println(tNumbers.get(i));
            }
        }
    }
}
