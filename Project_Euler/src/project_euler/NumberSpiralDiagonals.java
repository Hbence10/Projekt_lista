package project_euler;

import java.util.*;
import java.awt.*;
import java.math.BigInteger;
import javax.swing.*;

public class NumberSpiralDiagonals {

    public static void main(String[] args) {
        ArrayList<BigInteger> cornerNumbers = new ArrayList<BigInteger>();

        BigInteger goal = new BigInteger("1001").pow(2);

        BigInteger rightTop = new BigInteger("4");
        BigInteger rightBottom = new BigInteger("1");
        BigInteger leftBottom = new BigInteger("2");
        BigInteger leftTop = new BigInteger("3");

        BigInteger rightTopOrigin = new BigInteger("1");
        BigInteger rightBottomOrigin = new BigInteger("1");
        BigInteger leftBottomOrigin = new BigInteger("1");
        BigInteger leftTopOrigin = new BigInteger("1");

        while (!rightTop.toString().equals(goal.toString())) {
            cornerNumbers.add(rightBottomOrigin.add(rightBottom.multiply(new BigInteger("2"))));
            rightBottomOrigin = rightBottomOrigin.add(rightBottom.multiply(new BigInteger("2")));
            rightBottom = rightBottom.add(new BigInteger("4"));

            cornerNumbers.add(leftBottomOrigin.add(leftBottom.multiply(new BigInteger("2"))));
            leftBottomOrigin = leftBottomOrigin.add(leftBottom.multiply(new BigInteger("2")));
            leftBottom = leftBottom.add(new BigInteger("4"));

            cornerNumbers.add(leftTopOrigin.add(leftTop.multiply(new BigInteger("2"))));
            leftTopOrigin = leftTopOrigin.add(leftTop.multiply(new BigInteger("2")));
            leftTop = leftTop.add(new BigInteger("4"));
//            
            cornerNumbers.add(rightTopOrigin.add(rightTop.multiply(new BigInteger("2"))));
            rightTopOrigin = rightTopOrigin.add(rightTop.multiply(new BigInteger("2")));
            rightTop = rightTop.add(new BigInteger("4"));

            if (rightTopOrigin.toString().equals(goal.toString())) {
                break;
            }
        }
        
        BigInteger sum = new BigInteger("0");

        for(BigInteger i : cornerNumbers){
            sum = sum.add(i);
        }
        System.out.println(cornerNumbers);
        System.out.println(sum);
    }
}
