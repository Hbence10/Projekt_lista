package project_euler;
import java.util.* ;
import java.awt.*;
import javax.swing.*;

public class DistinctPowers {
    public static void main(String[] args) {
        HashSet<Double> products = new HashSet<Double>();
        for(int i = 2; i<=100; i++){
            for(int j = 2; j<=100; j++){
                products.add(Math.pow(j, i));
            }
        }
        System.out.println(products.size());
    }
}