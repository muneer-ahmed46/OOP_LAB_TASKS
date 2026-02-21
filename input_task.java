//  25CS046
import java.util.Scanner;
public class input_task {
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter University Name : ");
        String uni=sc.nextLine();

        System.out.print("Enter Department Name : ");
        String dpt=sc.nextLine();

        System.out.print("Enter Quantity : ");
       int quant = sc.nextInt();

        for (int i = 1; i <=quant ; i++) {
            System.out.println("Roll NO: 25CS "+i);
        }
    }
}
