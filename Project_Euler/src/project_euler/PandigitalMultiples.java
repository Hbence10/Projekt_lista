package project_euler;

import java.util.ArrayList;
import java.util.Collections;

public class PandigitalMultiples {
    public static void main(String[] argsa) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for(int i = 1; i < 10000; i++){
            String base = String.valueOf(i);
            for(int j = 2; j <= 9; j++){
                if(base.length()>= 9){
                    break;
                }
                base += (i*j);
            }

            ArrayList<String> characters = new ArrayList<>();
            for(String j : base.split("")){
                if(!characters.contains(j)){
                    characters.add(j);
                }
            }

            if(characters.size() == 9 && base.length() == 9 && !characters.contains("0")){
                numbers.add(Integer.valueOf(base));
            }
        }

        System.out.println(Collections.max(numbers));
    }
}
