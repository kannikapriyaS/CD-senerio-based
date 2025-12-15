//Q13.Write a java program to display mobile battery status (full, moderate, low).
import java.util.Scanner;
public class Main
{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        if(n==100 || n>=80)
        {
            System.out.println("Battery full");
        }
        else if(n>=50 && n<80)
        {
            System.out.println("50% consumed");
        }
        else{
            System.out.println("Low battery");
        }
    }
}
