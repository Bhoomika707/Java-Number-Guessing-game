import java.util.Scanner;

public class GuessGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int secret = 64;

        int guess;

        while(true){

            System.out.print("Guess number: ");

            guess = sc.nextInt();

            if(guess < secret){

                System.out.println("Too low");

            }

            else if(guess > secret){

                System.out.println("Too high");

            }

            else{

                System.out.println("Correct!");

                break;

            }

        }

    }

}