//Q10.Write a java program to print "Stop / Ready / Go" based on traffic light color.
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String a = sc.nextLine();
        
        if(a.equals("red"))
        {
            System.out.println("stop");
        }
         else if(a.equals("yellow")){
            System.out.println(" ready");
        }
         else if(a.equals("green")){
             System.out.println("go");
         }
    }
}

