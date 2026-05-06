import java.util.Scanner;
public class BurgerShopTK {
    public static void main(String[] args) {
        Header();
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the number of burgers: ");
        int n = in.nextInt();
        double BurgerPrice = TotalPrice(1.69, n);

        System.out.print("Enter the number of fries: ");
        int f = in.nextInt();
        double FriesPrice = TotalPrice(1.09, f);

        System.out.print("Enter the number of Soda: ");
        int s = in.nextInt();
        System.out.println();
        double SodaPrice = TotalPrice(0.99, s );

        double result = BurgerPrice + FriesPrice + SodaPrice;//// Total price before tax
        System.out.printf("Total before tax: $" + "%.2f",result);
        System.out.println();

        double tax = result * 6.5 / 100 ;//// The tax for the meal
        System.out.printf("Tax: $" + "%.2f",tax);
        System.out.println();

        double total = result + tax;//// Total of money the customer have to pay
        System.out.printf("Total after tax: $" + "%.2f",total);
        System.out.println();

        System.out.print("Enter amount tendered: $");
        double amount = in.nextDouble();

        double change = amount - total;
        System.out.printf("Change: $" + "%.2f",change);
        System.out.println();

        Footer();
    }
    public static void Header() {
        System.out.println("""
                *******************************************************************
                * Program : MyBurgerSpot . java                                   *
                * Date : September 25 , 2024                                      *
                * Purpose : Demonstrate the use of methods and user inputs        *
                * Author : Tan Khuong Chau , University of Bridgeport             *
                * Course : Introduction to Computing 1 with Java                  *
                *******************************************************************
                """);
    }
    public static double TotalPrice(double a, double b) {
        return a * b;
    }
    public static void Footer(){
        System.out.println("""
                *******************************************************************
                *                        Have a good meal                         *
                *******************************************************************
                """);
    }
}
