import java.util.Scanner;
public class SalaryTotal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Wage noPay = new Wage();

        header();

        System.out.print("Enter employee's name: ");
        String name = sc.nextLine();
        System.out.print("Enter hours worked: ");
        double hours = sc.nextDouble();
        Wage Employee1 = new Wage();
        Employee1.setName(name);
        Employee1.setHour(hours);
        System.out.println(Employee1);

    }
    public static void header(){
        System.out.println("""
                *******************************************************************
                *         Program: Classes and User Input.java                    *
                *         Date:   October 9 ,2024                                 *
                *  Purpose: Demonstrate the use of methods and user inputs by     *
                *           implementing a basic calculator using both void       *
                *           methods                                               *
                *         Author: Tan Khuong Chau, University of Bridgeport       *
                *         Course: Introduction to Computing 1 with Java           *
                *                         My Wages Calculator                     *
                *   Pay rate per hour: $ 23.67                                    *
                *   Taxes Withheld:                                               *
                *   Federal income tax: 12.18%                                    *
                *   Medicare: 1.45%                                               *
                *   Social Security: 4.2%                                         *
                *   NYS income tax: 3.55%                                         *
                *   NYS income tax: 2.28%                                         *
                *   Union due: $10.00                                             *l
                *******************************************************************
                """);
    }
}
