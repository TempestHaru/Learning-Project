import java.util.Scanner;
import java.util.Random;
public class GuesserGame {
    public static void main(String[] args) {

        header();

        Scanner sc = new Scanner(System.in);
        System.out.println("""
        Let's start!!
        I am thinking about a number from 1 to 100...
        """);
        System.out.print("Enter the number you guessed (or 0 to exit): ");
        int num = sc.nextInt();
        int computerGuess = random();
        int count = 1;

        if (num == 0){
            System.out.println("""
        
        Thanks for using Guesser!
        """);
        }
        if (num != 0) {
            while (num != computerGuess && count < 6) {
                validation(num, computerGuess);
                System.out.print("Guess again: ");
                num = sc.nextInt();
                count++;
            }
            if (count == 6 && num != computerGuess) {
                System.out.println("You failed to guess it!!");
            }

            if (num == computerGuess) {
                System.out.println("Congratulations! You guessed it!!");
                System.out.println("You have guessed " + count + " time!!");
            }
            System.out.println("""
        
                Let's play again!!
        
                I am thinking about a number from 1 to 100...
                """);
            System.out.print("Enter the number you guessed (or 0 to exit): ");
            int num2 = sc.nextInt();
            if (num2 == 0){
                System.out.println("""
        
                Thanks for using Guesser!
                """);
            }
            if (num2 != 0) {
                while (num2 != computerGuess && count < 6) {
                    validation(num2, computerGuess);
                    System.out.print("Guess again: ");
                    num2 = sc.nextInt();
                    count++;
                }
                if (count == 6 && num2 != computerGuess) {
                    System.out.println("You failed to guess it!!");
                }

                if (num2 == computerGuess) {
                    System.out.println("Congratulations! You guessed it!!");
                    System.out.println("You have guessed " + count + " time!!");
                }
            }
        }


    }
    public static int random(){
        Random rand = new Random();
        return  rand.nextInt(1,100);
    }
    public static void validation(int num, int computerGuess){
        if (num > computerGuess) {
            System.out.println("Too High!!");
        }
        if (num < computerGuess) {
            System.out.println("Too Low!!");
        }
    }
    public static void header(){
        System.out.println("""
                *******************************************************************
                *  Program: UserInputs.java                                       *
                *  Date:   October 30 ,2024                                       *
                *  Purpose: A game to guess the number from 1 to 100              *
                *  Author: Tan Khuong Chau, University of Bridgeport              *
                *  Course: Introduction to Computing 1 with Java                  *
                *******************************************************************
                *   Welcome to the guessing game                                  *
                *   I will think of a number from 1 to 100 try to guess it        *
                *   After each guess I will tell whether that number is high or   *
                *   lower than my guess. You have 6 guesses left!                 *
                *******************************************************************
                """);
    }
}