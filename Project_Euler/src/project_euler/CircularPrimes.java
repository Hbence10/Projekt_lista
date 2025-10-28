package project_euler;

import java.util.ArrayList;
import java.util.Arrays;

public class CircularPrimes {

    public static String factorial(String baseNumber){
        return "";
    }

    public static void main(String[] args) {
        ArrayList<Integer> primes = new ArrayList<Integer>(Arrays.asList(2,3,5,7));

        for(int i =8; i < 100; i++){
            ArrayList<Boolean> checkerList = new ArrayList<>();

            int counter = 0;
            while(!checkerList.contains(true)){
                checkerList.add(i%primes.get(counter)==0);
                counter+=1;

                if(counter == primes.size()){
                    break;
                }
            }

            if(!checkerList.contains(true)){
                primes.add(i);
            }
        }




    }
}
