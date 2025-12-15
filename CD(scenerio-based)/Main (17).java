//Q17.Write a java program to assign different ticket prices based on day of the week (weekday/weekend).
import java.util.Scanner;
public class Main
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int  sp=sc.nextInt();
        if(sp>=1 && sp<=5)
        {
            System.out.println("Weekday: "+150);
        }
        else{
            System.out.println("Weekend: "+250);
        }
    }
}
