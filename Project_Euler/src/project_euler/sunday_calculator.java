package project_euler;

import java.util.*;

public class sunday_calculator {

    public static void main(String[] args) {
        ArrayList<String> nameOfDays = new ArrayList<String>(Arrays.asList("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
        ArrayList<String> firstYear = new ArrayList<String>();

        ArrayList<Integer> numberOfDaysInMonth = new ArrayList<Integer>(Arrays.asList(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31));
        ArrayList<Integer> numberOfDaysInMonthLoop = new ArrayList<Integer>(Arrays.asList(31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31));
        int numberOfDays = 0;

        loop:
        while (numberOfDays <= 365) {
            for (int i = 0; i < 7; i++) {
                if (numberOfDays == 365) {
                    break loop;
                }
                firstYear.add(nameOfDays.get(i));
                numberOfDays += 1;
            }
        }

        int numberOfYear = 1901;

        ArrayList<ArrayList<String>> years = new ArrayList<ArrayList<String>>();
        years.add(firstYear);

        int prevYear = 0;

        while (numberOfYear < 2001) {
            int daysOfYear = 0;
            int dayCounter = 0;

            int firstDayIndex = 0;
            if (numberOfYear % 4 == 0) {
                daysOfYear = 366;
                firstDayIndex = nameOfDays.indexOf(years.get(prevYear).get(daysOfYear - 2)) + 1;

            } else {
                daysOfYear = 365;
                firstDayIndex = nameOfDays.indexOf(years.get(prevYear).get(daysOfYear - 1)) + 1;
            }

            String firstDay = "";

            if (firstDayIndex < 7) {
                firstDay = nameOfDays.get(firstDayIndex);
            } else {
                firstDay = nameOfDays.get(firstDayIndex - 7);
            }

            ArrayList<String> eachYear = new ArrayList<String>();

            days:
            while (dayCounter <= daysOfYear + 1) {
                for (int i = nameOfDays.indexOf(firstDay); i < nameOfDays.indexOf(firstDay) + 7; i++) {
                    if (dayCounter == daysOfYear) {
                        break days;
                    }

                    if (i < 7) {
                        eachYear.add(nameOfDays.get(i));
                    } else {
                        eachYear.add(nameOfDays.get(i - 7));
                    }

                    dayCounter += 1;
                }
            }

            years.add(eachYear);
            prevYear++;
            numberOfYear++;
        }
        
        years.remove(0);
        

        int sum = 0;
        for (ArrayList<String> i : years) {
            int firstDayOfMont = 0;
            ArrayList<Integer> yearsType = new ArrayList<Integer>();

            if (i.size() == 365) {
                yearsType = numberOfDaysInMonth;
            } else if (i.size() == 366) {
                yearsType = numberOfDaysInMonthLoop;
            }
            
            for (int j = 0; j < 12; j++) {
                if (i.get(firstDayOfMont).equals("Sunday")) {
                    sum += 1;
                }
                firstDayOfMont += yearsType.get(j);
            }
        }
        
        System.out.println(sum);
    }
}
