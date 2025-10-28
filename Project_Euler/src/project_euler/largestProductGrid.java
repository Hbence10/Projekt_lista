package project_euler;

import java.util.*;
import java.io.File;

public class largestProductGrid {

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> rows = new ArrayList<ArrayList<Integer>>();
        ArrayList<List<Integer>> fourPairs = new ArrayList<List<Integer>>();
        ArrayList<Long> allSum = new ArrayList<Long>();

        try {
            File txt = new File("src\\grid.txt");
            Scanner reader = new Scanner(txt);

            while (reader.hasNextLine()) {
                ArrayList<Integer> row = new ArrayList<Integer>();
                String[] splittedRow = reader.nextLine().split(" ");

                for (int i = 0; i < splittedRow.length; i++) {
                    row.add(Integer.valueOf(splittedRow[i]));
                }

                rows.add(row);
            }

        } catch (Exception e) {
        }

        for (int i = 0; i < rows.size(); i++) { // ballrol jobbra
            for (int j = 0; j < 17; j++) {
                fourPairs.add(rows.get(i).subList(j, j + 4));
            }
        }

        for (int i = 0; i < rows.size(); i++) { //jobbrol balra
            for (int j = 20; j > 3; j--) {
                fourPairs.add(rows.get(i).subList(j - 4, j));
            }
        }

        for (int i = 0; i < 17; i++) { //fentrol le
            for (int j = 0; j < 20; j++) {
                List<Integer> colum = new ArrayList<Integer>();
                for (int k = i; k < i + 4; k++) {
                    colum.add(rows.get(k).get(j));
                }
                fourPairs.add(colum);
            }
        }

        ArrayList<ArrayList<Integer>> reverseRows = new ArrayList<ArrayList<Integer>>();
        for (int i = 19; i >= 0; i--) {
            reverseRows.add(rows.get(i));
        }

        for (int i = 0; i < 17; i++) { //lentrol fel
            for (int j = 0; j < 20; j++) {
                List<Integer> colum = new ArrayList<Integer>();
                for (int k = i; k < i + 4; k++) {
                    colum.add(reverseRows.get(k).get(j));
                }
                fourPairs.add(colum);
            }
        }

        for (int i = 0; i < 17; i++) { //jobboldali atlo
            for (int j = 0; j < 17; j++) {
                List<Integer> diagonal = new ArrayList<Integer>();
                for (int k = 0; k < 4; k++) {
                    diagonal.add(rows.get(i + k).get(j + k));
                }
                fourPairs.add(diagonal);
            }
        }

        for (int i = 19; i >= 3; i--) { //baloldali atlo
            for (int j = 19; j >= 3; j--) {
                List<Integer> diagonal = new ArrayList<Integer>();
                for (int k = 0; k < 4; k++) {
                    diagonal.add(reverseRows.get(i - k).get(j - k));
                }
                fourPairs.add(diagonal);
            }
        }

        for (int i = 0; i < fourPairs.size(); i++) {
            long sum = 1;
            for (int j = 0; j < fourPairs.get(i).size(); j++) {
                sum *= fourPairs.get(i).get(j);
            }
            allSum.add(sum);
        }

        System.out.println(Collections.max(allSum));
    }
}
