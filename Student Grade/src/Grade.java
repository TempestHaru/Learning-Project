import java.util.*;
import java.io.*;

public class Grade {
    public static void main(String[] args)  {
        base();
        double highestAverage = Double.MIN_VALUE;
        double lowestAverage = Double.MAX_VALUE;

        try (Scanner sc = new Scanner(new File("infile.txt"))) {
            while (sc.hasNextLine()) {
                String name = sc.next();
                char[] nameChar = new char[10];
                fillCharArray(nameChar, name);

                String ssNumber = sc.next();
                char[] ssnChar = new char[9];
                fillCharArray(ssnChar, ssNumber);

                double grade1 = sc.nextDouble();
                double grade2 = sc.nextDouble();
                double grade3 = sc.nextDouble();
                double grade4 = sc.nextDouble();

                String newSsn = modifiedSSN(ssNumber);
                double average = calMean(grade1,grade2,grade3,grade4);
                char grade = letterGrade(average);
                String distinction = hasDistinction(grade1, grade2, grade3, grade4, average);
                double range = calRange(grade1, grade2, grade3, grade4);

                display(name,newSsn,average,grade,distinction,range);

                highestAverage = Math.max(highestAverage, average);
                lowestAverage = Math.min(lowestAverage, average);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
        System.out.printf("\nHighest Average: %.1f%n", highestAverage);
        System.out.printf("Lowest Average: %.1f%n", lowestAverage);
    }
    public static void base() {
        System.out.printf("%-16s%-10s%13s%10s%15s%10s\n", "NAME","SSNUMBER","AVERAGE", "GRADE","DISTINCTION","RANGE");
        System.out.printf("%-16s%-10s%13s%10s%15s%10s\n","----","---------","-------","-----","-----------","-----");
    }

    public static void fillCharArray(char[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            if (i < value.length()) {
                array[i] = value.charAt(i);
            } else {
                array[i] = ' ';
            }
        }
    }

    public static String modifiedSSN(String socialSecurity) {
        return socialSecurity.substring(0,3)+"-"+socialSecurity.substring(3,5)+"-"+socialSecurity.substring(5,9);
    }
    public static double calMean(double grade1, double grade2, double grade3,double grade4) {
        return grade1*0.2 + grade2*0.2 + grade3*0.2 + grade4*0.4;
    }

    public static char letterGrade(double mean) {
        double x = mean/100;
        if (x >= 0.9) return 'A';
        if (x >= 0.8) return 'B';
        if (x >= 0.7) return 'C';
        if (x >= 0.6) return 'D';
        return 'F';
    }

    public static String hasDistinction(double score1, double score2, double score3, double score4, double average) {
        if( average/100 >= 0.9 && score1/100 >= 0.85 && score2/100 >= 0.85 && score3/100 >= 0.85 && score4/100 >= 0.85) return "YES";
        return "NO";
    }

    public static double calRange(double score1, double score2, double score3, double score4) {
        double maxScore = Math.max(Math.max(score1, score2), Math.max(score3, score4));
        double minScore = Math.min(Math.min(score1, score2), Math.min(score3, score4));
        return maxScore - minScore;
    }

    public static void display(String n, String ssn, double a, char g, String d, double r) {
        System.out.printf("%-16s%-16s%-12.1f%-9s%-16s%.1f\n", n, ssn, a, g, d, r);
    }
}