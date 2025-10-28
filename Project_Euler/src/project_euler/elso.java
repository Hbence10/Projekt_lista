package project_euler;

import java.util.*;

public class elso {

    public static void main(String[] args) {
        ArrayList<Integer> szamok = new ArrayList<Integer>();

        int sum = 0;

        for (int i = 0; i < 1000; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                szamok.add(i);
            }
        }

        for (int i : szamok) {
            sum += i;
        }

        System.out.println("1.: " + sum);
/*
        ArrayList<Integer> fibonacci = new ArrayList<Integer>();
        fibonacci.add(1);
        fibonacci.add(2);

        for (int i = 0; i < 4000000; i++) {
            fibonacci.add(fibonacci.get(fibonacci.size() - 1) + fibonacci.get(fibonacci.size() - 2));
            if (fibonacci.get(fibonacci.size() - 1) >= 4000000) {
                break;
            }
        }

        fibonacci.remove(fibonacci.size() - 1);

        int sum2 = 0;

        for (int i : fibonacci) {
            if (i % 2 == 0) {
                sum2 += i;
            }
        }

        System.out.println("2.: " + sum2);
        
        ArrayList<Integer> primek = new ArrayList<Integer>();
        primek.add(0, 2);
        primek.add(0, 3);
        primek.add(0, 5);
        primek.add(0, 7);

        long szam = 600851475143L;

        for (int i = 0; i < 100; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                primek.add(0, i);
            }
        }

        primek.remove(primek.indexOf(1));
    
        for (int i =100; i<500000; i++){
            ArrayList<Boolean> prime = new ArrayList<Boolean>();
            for (int j : primek){
                prime.add(i%j==0);
            }
            if (!(prime.contains(true))) {
                primek.add(0,i);
            }
            
            if (primek.size()==10001) {
                break;
            }
        }
        
        for(int i : primek){
            if (szam%i == 0) {
                System.out.println("3.: "+i);
                break;
            }
        }
         

        for (int i = 1; i < 1000000000; i++) {
            ArrayList<Boolean> oszthatosag = new ArrayList<Boolean>();
            for (int j = 1; j < 21; j++) {
                oszthatosag.add(i % j == 0);
            }

           if(!(oszthatosag.contains(false))){
               System.out.println("5.: "+i);
               break;
           }
        }

        System.out.println("7.:" + primek.get(0));*/
       
       ArrayList<Integer> primek = new ArrayList<Integer>();
        primek.add(0, 2);
        primek.add(0, 3);
        primek.add(0, 5);
        primek.add(0, 7);


        for (int i = 0; i < 100; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                primek.add(0, i);
            }
        }

        primek.remove(primek.indexOf(1));
    
        for (int i =100; i<2000001; i++){
            ArrayList<Boolean> prime = new ArrayList<Boolean>();
            for (int j : primek){
                prime.add(i%j==0);
            }
            if (!(prime.contains(true))) {
                primek.add(0,i);
                System.out.println(i);
            }
        }
        
        long sum2 = 0;
       for(int i : primek){
           sum2+=i;
       }
       
        System.out.println(sum2);
    }
}
