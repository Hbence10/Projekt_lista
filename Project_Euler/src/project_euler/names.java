package project_euler;

import java.util.*;
import java.io.File;

public class names {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>(Arrays.asList(""));
        ArrayList<Character> abc = new ArrayList<Character>(Arrays.asList(','));
        try {
            File txt = new File("src\\names.txt");
            Scanner reader = new Scanner(txt);

            while (reader.hasNextLine()) {
                String[] splitted = reader.nextLine().split(",");
                for (int i = 0; i < splitted.length; i++) {
                    names.add(splitted[i].replace("\"", ""));
                }
            }
        } catch (Exception e) {
            System.out.println("hiba");
        }

        for (char i = 'a'; i <= 'z'; i++) {
            abc.add(i);
        }
        
        Collections.sort(names);

        int sum = 0;
        System.out.println(names);
        System.out.println(abc);
        for(int i = 1; i<names.size(); i++){
            int nameSum = 0;
            String name = names.get(i).replace("\"", "").toLowerCase();
            for(int j = 0; j<name.length(); j++){
                nameSum += abc.indexOf(name.charAt(j));
            }
            sum += (nameSum * i);
        }
        System.out.println(sum);
    }
}
