package project_euler;

import java.util.*;
import java.io.File;

public class maxPath {

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> rows = new ArrayList<ArrayList<Integer>>();

        try {
            File txt = new File("src\\triangle1.txt");
            Scanner reader = new Scanner(txt);
            while (reader.hasNextLine()) {
                ArrayList<Integer> row = new ArrayList<Integer>();
                String[] splitted = reader.nextLine().split(" ");

                for (int i = 0; i < splitted.length; i++) {
                    row.add(Integer.valueOf(splitted[i]));
                }

                rows.add(row);
            }
        } catch (Exception e) {
        }

        ArrayList<Integer> biggestNumbers = new ArrayList<Integer>(Arrays.asList(rows.get(0).get(0)));

        int biggestsIndex = 0;
        for (int i = 1; i < rows.size(); i++) {
            List<Integer> choosed = rows.get(i).subList(biggestsIndex, biggestsIndex+2);
            int choosedNumber = Collections.max(choosed);
            biggestNumbers.add(choosedNumber);
            biggestsIndex = rows.get(i).indexOf(choosedNumber);
        }

        int sum = 0;
        for(int i : biggestNumbers){
            sum+=i;
        }
        
        System.out.println(sum);
    }
}
