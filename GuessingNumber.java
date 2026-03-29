
import java.util.Scanner;

public class GuessingNumber {

    public static void guessingNumber(int k) {
        Scanner sc = new Scanner(System.in);
        int number = 1 + (int) (10 * Math.random());//us Math.random inbuilt function that give value from 0.0 to 0.1 
        for (int i = 1; i <= k; i++) {
            System.out.print("Predict Value:");
            int Input = sc.nextInt();
            if (Input == number) {
                System.out.println("\u001B[32m  You Win ! You Prediction was Right\u001B[0m ");
                break;
            } else if (Input < number) {
                System.out.println("\u001B[31m The Number is Greater than\u001B[0m : " + Input);
            } else {
                System.out.println("4\u001B[31m The Number is Less  than\u001B[0m : " + Input);
            }

        }
        if (k == 4) {
            System.out.println("The Right NUmber is " + number);
        }
   
        sc.close();
    }

    public static void main(String[] args) {
        int k = 3;
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[033mGames List \n1. Number Guessing Game \n2.Exit\u001B[0m");
        System.out.println("Choose Game : ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("\u001B[33mYour Game Start Now \n You Have Only 3 try\u001B[0m");
                guessingNumber(k);
                break;
            default:
                System.out.println("Exit Succesfully");
                sc.close();
        }
    }
}
