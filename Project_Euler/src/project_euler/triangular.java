package project_euler;
import java.util.* ;

public class triangular {
    public static void main(String[] args) {
        for(int i = 10300;i<=1000000;i++){
            System.out.println(i);
            ArrayList<Integer> divisors = new ArrayList<Integer>();
            
            int tNumber = 0;
            for(int j = 1; j<i; j++){
                tNumber+=j;
            }
            
            
            for(int j = 1; j<=tNumber; j++){
                if(tNumber % j == 0){
                    divisors.add(j);
                }
            }
            
            System.out.println("divisors' length: " + divisors.size());
            
            if(divisors.size() > 500){
                System.out.println(tNumber);
                break;
            }
        }
    }
}