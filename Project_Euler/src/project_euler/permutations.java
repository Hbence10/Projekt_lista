package project_euler;

import java.util.*;
import java.awt.*;
import javax.swing.*;

public class permutations {

    public static void main(String[] args) {
        ArrayList<String> numbers = new ArrayList<String>();
        ArrayList<String> test2 = new ArrayList<String>();
        System.out.println("");
        int counter = 0;
        for (int i = 0; i <= 2; i++) { //elso
            String base = "";
            base += i;
            for (int k = 0; k <= 9; k++) { // masodik
                for (int l = 0; l <= 9; l++) { //harmadik  
                    for (int q = 0; q <= 9; q++) { //negyedik
                        for (int w = 0; w <= 9; w++) { // otodik
                            for (int e = 0; e <= 9; e++) { //hatodik
                                for (int r = 0; r <= 9; r++) { //hetedik
                                    for (int t = 0; t <= 9; t++) {//nyolcadik
                                        for (int z = 0; z <= 9; z++) { //kilencedik 
                                            for (int u = 0; u <= 9; u++) {
                                                String finalNumber = base + k + l + q + w + e + r + t + z + u;
                                                String[] splitted = finalNumber.split("");
                                                HashSet<String> test = new HashSet<>();

//                                               
                                                for (int x = 0; x < splitted.length; x++) {
                                                    test.add(splitted[x].toString());
                                                }

                                                if (test.size() == 10) {
                                                    if (!test2.contains(finalNumber)) {
                                                        test2.add(finalNumber);
                                                        counter += 1;
                                                        System.out.println(counter);
                                                        System.out.println(finalNumber);
                                                    }

                       
                                                }

                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        System.out.println(test2.get(999999));
    }
}
