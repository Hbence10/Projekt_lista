package project_euler;

import java.util.ArrayList;

public class Pentagonal_Number {
    public static void main(String[] args) {
        ArrayList<Integer> pentagonalNumbers = new ArrayList<>();

        for(int i = 1; i <= 3000; i++){
            pentagonalNumbers.add((i * (3* i - 1)) / 2);
        }

        for(int i = 0; i<pentagonalNumbers.size(); i++){
            for(int j = i+1; j<pentagonalNumbers.size(); j++){
                if(pentagonalNumbers.contains(pentagonalNumbers.get(i) + pentagonalNumbers.get(j)) && pentagonalNumbers.contains(Math.abs(pentagonalNumbers.get(i) - pentagonalNumbers.get(j))) ){
                    System.out.println(Math.abs(pentagonalNumbers.get(i) - pentagonalNumbers.get(j)));
                    break;
                }
            }
        }
    }
}
