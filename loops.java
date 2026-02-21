//25CS046
public class loops {
    public static void  main (String[] args){

        int initial_salary=50000;
        System.out.println("Initial Salary="+initial_salary);

        for (int year =1; year<=5; year++){
            initial_salary= initial_salary+2000;
            System.out.println("Salary after year "+ year + ":"+ initial_salary);
        }
    }
}