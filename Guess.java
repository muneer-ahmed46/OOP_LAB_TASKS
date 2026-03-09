import java.util.Scanner;
public class Guess {
   public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
        int a=18;
        int guess;
       System.out.print("Enter Any Guess:");
       guess=sc.nextInt();
        while (guess!=a){

        if(guess>a){
            System.out.println("Greater than guess");
            guess= sc.nextInt();
        }
        if (guess<a){
            System.out.println("Guess is lesser");
            guess = sc.nextInt();
        }
        if (guess==a){
                System.out.println("Correct Guess!");
            }
        }
    }
}
