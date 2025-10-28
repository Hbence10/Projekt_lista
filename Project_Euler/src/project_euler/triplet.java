package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class triplet {

    public static void main(String[] args) {
        for (int i = 1; i <= 999; i++) {
            for (int j = 1; j <= 999; j++) {
                for (int k = 1; k <= 999; k++) {

                    if (Math.pow(i, 2) + Math.pow(j, 2) == Math.pow(k, 2) && i < j && j<k && i + j + k == 1000) {
                        System.out.println(i * j * k);
                    }
                }
            }
        }
    }
}
