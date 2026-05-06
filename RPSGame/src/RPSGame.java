import java.util.*;

public class RPSGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        header();
        int gameCount = 1;
        game(gameCount);

        int win=0;
        int lose=0;
        int tie=0;
        int count=1;

        while(count <= 5){
            prompt(count);
            int humanChoice = sc.nextInt();
            int comChoice = random();
            final int ROCK =0;
            final int PAPER =1;
            final int SCISSORS =2;

            if(humanChoice==ROCK&&comChoice==PAPER){
                System.out.println("You threw ROCK ! I threw PAPER !");
                System.out.println("I won ! You suck human.");
                lose++;
            }
            if(humanChoice==ROCK&&comChoice==SCISSORS){
                System.out.println("You threw ROCK ! I threw SCISSORS !");
                System.out.println("You are good.");
                win++;
            }

            if(humanChoice==SCISSORS&&comChoice==ROCK){
                System.out.println("You threw SCISSORS ! I threw ROCK !");
                System.out.println("I won ! You suck human.");
                lose++;
            }
            if(humanChoice==SCISSORS&&comChoice==PAPER){
                System.out.println("You threw SCISSORS ! I threw PAPER !");
                System.out.println("You are good.");
                win++;
            }

            if(humanChoice==PAPER&&comChoice==SCISSORS){
                System.out.println("You threw PAPER ! I threw SCISSORS !");
                System.out.println("I won ! You suck human.");
                lose++;
            }
            if(humanChoice==PAPER&&comChoice==ROCK){
                System.out.println("You threw PAPER ! I threw ROCK !");
                System.out.println("You are good.");
                win++;
            }

            if(humanChoice==comChoice){
                if(humanChoice==ROCK){
                    System.out.println("You threw ROCK ! I threw ROCK !");
                }
                if(humanChoice==PAPER){
                    System.out.println("You threw PAPER ! I threw PAPER !");
                }
                if(humanChoice==SCISSORS){
                    System.out.println("You threw SCISSORS ! I threw SCISSORS !");
                }
                System.out.println("A draw!");
                tie++;
            }
            count++;
        }
        System.out.print("\nKeep playing? ( [1] Yes, [2] No) ");
        int play = sc.nextInt();
        while (play==1){
            gameCount++;
            game(gameCount);
            count=1;
            while(count <= 5){
                prompt(count);
                int humanChoice = sc.nextInt();
                int comChoice = random();
                final int ROCK =0;
                final int PAPER =1;
                final int SCISSORS =2;

                if(humanChoice==ROCK&&comChoice==PAPER){
                    System.out.println("You threw ROCK ! I threw PAPER !");
                    System.out.println("I won ! You suck human.");
                    lose++;
                }
                if(humanChoice==ROCK&&comChoice==SCISSORS){
                    System.out.println("You threw ROCK ! I threw SCISSORS !");
                    System.out.println("You are good.");
                    win++;
                }

                if(humanChoice==SCISSORS&&comChoice==ROCK){
                    System.out.println("You threw SCISSORS ! I threw ROCK !");
                    System.out.println("I won ! You suck human.");
                    lose++;
                }
                if(humanChoice==SCISSORS&&comChoice==PAPER){
                    System.out.println("You threw SCISSORS ! I threw PAPER !");
                    System.out.println("You are good.");
                    win++;
                }

                if(humanChoice==PAPER&&comChoice==SCISSORS){
                    System.out.println("You threw PAPER ! I threw SCISSORS !");
                    System.out.println("I won ! You suck human.");
                    lose++;
                }
                if(humanChoice==PAPER&&comChoice==ROCK){
                    System.out.println("You threw PAPER ! I threw ROCK !");
                    System.out.println("You are good.");
                    win++;
                }

                if(humanChoice==comChoice){
                    if(humanChoice==ROCK){
                        System.out.println("You threw ROCK ! I threw ROCK !");
                    }
                    if(humanChoice==PAPER){
                        System.out.println("You threw PAPER ! I threw PAPER !");
                    }
                    if(humanChoice==SCISSORS){
                        System.out.println("You threw SCISSORS ! I threw SCISSORS !");
                    }
                    System.out.println("A draw!");
                    tie++;
                }
            count++;
            }
            System.out.print("\nKeep playing? ( [1] Yes, [2] No)");
            play = sc.nextInt();
        }
        System.out.print("""
        
        Game Statistics:
        
        +-----------------------------------------------------------------------+
        |   Wins    |   Ties    |   Losses  |   Games played  | Percentage Won  |
        |-----------+-----------+-----------+-----------------+-----------------|
        """);
        double percent =((double)win/(5*gameCount)*100);
        System.out.printf("|     %1d     |     %1d     |      %1d    |         %1d       |       %1.1f%s     |\n",win,tie,lose,gameCount,percent,"%");
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("\nThank you for using RPS Game!\n");
        footer();
    }
    public static void prompt(int ct){
        System.out.println("\n-----------");
        System.out.println("- ROUND "+ct+" -");
        System.out.println("-----------");
        System.out.print("What do you throw ? [0] Rock , [1] Paper , [2] Scissors ? ");
    }
    public static void game(int gc){
        System.out.println("**********");
        System.out.println("* GAME "+gc+" *");
        System.out.println("**********");
    }

    public static int random(){
        Random rand = new Random();
        return  rand.nextInt(0,3);
    }

    public static void header(){
        System.out.println("""
                *************************************************************************
                *  Program: RPSGame.java                                                *
                *  Date:    November 15 ,2024                                           *
                *  Purpose: A program to play rock paper scissors                       *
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