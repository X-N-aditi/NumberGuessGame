// Mini Project

// Number guessing game

import java.util.Scanner;
class GuessGame {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int userguess = 0;
        int attempts = 0;
        int randomNumber = (int)(Math.random() * 100) + 1;

        System.out.println("----------------------Number Guess game-----------------------------");
        System.out.println("I' am thinking a number between 1 to 100!");
        System.out.println("Try to guess the number");

        while(userguess != randomNumber){
            System.out.println("Enter your number: ");
            userguess = sc.nextInt();
            attempts++;

            if(userguess == randomNumber){
                System.out.println("Congratulations!, Your guessed the correct!");
            }else {
                System.out.println("Oops! sorry, your number is not matches");
            }
        }
        sc.close();
    }
}