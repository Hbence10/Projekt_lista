package project_euler;

import java.util.ArrayList;
import java.util.Collections;

public class Reciprocal_Cycles {
    public static void main(String[] args) {
        ArrayList<Integer> remnants = new ArrayList<>();
        ArrayList<Integer> asd = new ArrayList<>();

        for(int i = 1; i<=1000; i++){
            String result = String.valueOf(1.0/i);
            String remnant = result.substring(2);

            String cycle = "";
//            System.out.println(remnant);
            ArrayList<String> characters = new ArrayList<String>();
            for(int j = 0; j < remnant.length(); j++){
                if(cycle.length()>1) {
                    if(remnant.charAt(j) == cycle.charAt(0) && remnant.charAt(j+1) == cycle.charAt(1)){
                        asd.add(cycle.length());
                        break;
                    }
                }
                cycle += remnant.charAt(j);
            }
//            System.out.println("a: " + cycle);
//            System.out.println(cycle);
        }
        System.out.println(asd.indexOf(Collections.max(asd)));
    }
}
