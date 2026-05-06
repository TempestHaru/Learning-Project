import java.util.*;
import java.io.*;
public class CalcUsingFile {
    public static void main(String[] args) throws IOException {
        header();
        Scanner sc = new Scanner(new FileReader("data.txt")); ////Scanning the file
        System.out.println("The table below reflects the result after each operation is applied to the specified numbers.");
        System.out.println();
        System.out.printf("%-8s %11s%19s %10s\n","Number 1","Number 2","Operation","Result");
        System.out.printf("%-8s %11s%19s %10s\n","--------","--------","---------","------");
        while (sc.hasNextInt()) { ////
            int operation = sc.nextInt();
            int number1 = sc.nextInt();
            int number2 = sc.nextInt();
            apply(operation, number1, number2);
        }
        sc.close();
        System.out.println();
        footer();
    }
    public static void apply(int a, int b, int c) {
        final int ADD = 1;
        final int SUB = 2;
        final int MUL = 3;
        final int DIV = 4;

        if (a == ADD) {
            int sum = b + c;
            System.out.printf("%-2d %15d %20s %10d\n", b, c,"Addition", sum);
        }
        if (a == SUB) {
            int sub = b - c;
            System.out.printf("%-2d %15d %20s %10d\n", b, c,"Subtraction", sub);
        }
        if (a == MUL) {
            int mul = b * c;
            System.out.printf("%-2d %15d %20s %10d\n", b, c,"Multiplication", mul);
        }
        if (a == DIV) {
            int div = b / c;
            System.out.printf("%-2d %15d %20s %10d\n", b, c,"Division", div);
        }
    }
    public static void header(){
        System.out.println("""
                *************************************************************************
                *  Program: CalcUsingFile.java                                          *
                *  Date:    November 14 ,2024                                           *
                *  Purpose: A program using the information in the file to calculate    *
                *           and give back results when it done                          *
                *  Author:  Tan Khuong Chau, University of Bridgeport                   *
                *  Course:  Introduction to Computing 1 with Java                       *
                *************************************************************************
                """);
    }
    public static void footer(){
        System.out.println("""
                ************************************************
                *                End of program                *
                *                   Goodbye!!                  *
                ************************************************
                """);
    }
}
