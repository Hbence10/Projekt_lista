package project_euler;
import java.util.* ;
import javax.swing.*;

public class PrimePermutations {
    public static boolean checkPermutations(String originalNumber, String number2, String number3){
        ArrayList<Integer> number1List = new ArrayList<>();
        ArrayList<Integer> number2List = new ArrayList<>();
        ArrayList<Integer> number3List = new ArrayList<>();
        
        for(int i = 0; i<4; i++){
            number1List.add(Integer.valueOf(String.valueOf(originalNumber.charAt(i))));
            number2List.add(Integer.valueOf(String.valueOf(number2.charAt(i))));
            number3List.add(Integer.valueOf(String.valueOf(number3.charAt(i))));
        }
        
        Collections.sort(number1List);
        Collections.sort(number2List);
        Collections.sort(number3List);
        
        ArrayList<Boolean> check = new ArrayList<Boolean>();
        
        for(int i = 0; i<4; i++){
            check.add(number1List.get(i) == number2List.get(i) && number1List.get(i) == number3List.get(i) && number2List.get(i) == number2List.get(i));
        }
        
        return !check.contains(false);
    }
    
    public static void main(String[] args) {
         ArrayList<Integer> primek = new ArrayList<Integer>();

        primek.add(2);
        primek.add(3);
        primek.add(5);
        primek.add(7);

        for (int i = 0; i < 100; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                primek.add(i);
            }
        }

        primek.remove(primek.indexOf(1));

        for (int i = 100; i < 10000; i++) {
            ArrayList<Boolean> prime = new ArrayList<Boolean>();
            for (int j : primek) {
                prime.add(i % j == 0);
            }
            if (!(prime.contains(true))) {
                primek.add(i);
            }
        } //168
        
        for(int i = 168; i<primek.size(); i++){
            int originalNumber = primek.get(i);
            
            for(int j = 1; j<=5000; j++){
                int number2 = originalNumber + j;
                int number3 = originalNumber + (j*2);
                
                if(primek.contains(number2) && primek.contains(number3)){
                    if(checkPermutations(String.valueOf(originalNumber), String.valueOf(number2), String.valueOf(number3))){
                        System.out.println(originalNumber);
                        System.out.println(number2);
                        System.out.println(number3);
                    }
                }
            }
        }
       
     
    }
}