package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class IntegerRightTriangles {

    public static void main(String[] args) {
        for (int p = 1; p <= 1000; p++) {
            for (int i = 1; i < p; i++) {
                for (int j = 1; j < p; j++) {
                    for (int k = 1; k < p; k++) {
                        if (i < j && j < k && i < k && i + j + k == p && Math.pow(i, 2) + Math.pow(j, 2) == Math.pow(k, 2)) {
                            System.out.println("a: " + i + " b: " + j + " c: " + k);
                            System.out.println("p: " + p);
                        }
                    }
                }
            }
        }
    }
}
