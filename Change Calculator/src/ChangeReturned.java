import java.util.Scanner;
public class ChangeReturned {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Change noMoney = new Change();

        header();

        System.out.println("Let's try this program 3 times....");

        System.out.print("How much change do you need (in cents) ? " );////1st Time
        double moneyIn = sc.nextDouble();

        Change moneyOut = new Change();
        moneyOut.setMoney(moneyIn);
        System.out.print(moneyOut);

        System.out.print("How much change do you need (in cents) ? " );////2nd Time
        double moneyIn2 = sc.nextDouble();

        Change moneyOut2 = new Change();
        moneyOut2.setMoney(moneyIn2);
        System.out.print(moneyOut2);

        System.out.print("How much change do you need (in cents) ? " );////3rd Time
        double moneyIn3 = sc.nextDouble();

        Change moneyOut3 = new Change();
        moneyOut3.setMoney(moneyIn3);
        System.out.print(moneyOut3);

        footer();
    }
    public static void header(){
        System.out.println("""
                *******************************************************************
                *  Program: UserInputs.java                                       *
                *  Date:   October 9 ,2024                                        *
                *  Purpose: Demonstrate the use of methods and user inputs by     *
                *           implementing a basic calculator using both void       *
                *           methods                                               *
                *  Author: Tan Khuong Chau, University of Bridgeport              *
                *  Course: Introduction to Computing 1 with Java                  *
                *******************************************************************
                *      A program that demonstrates a simple change calculator     *
                *******************************************************************
                """);
    }
    public static void footer(){
        System.out.println("""
                *************************************************
                *                 End of program                *
                *************************************************
                """);
    }
}
