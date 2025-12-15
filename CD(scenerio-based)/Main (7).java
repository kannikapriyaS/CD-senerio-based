//Q7.Write a java program to calculate electricity bill using slab rates (0–100 free, 101–300 = ₹5/unit, >300 = ₹10/unit) and apply surcharge if consumption exceeds 500 units.
import java.util.Scanner;
public class Main
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nm=sc.nextInt();
        int b=nm-100;
        if(b>100 && b<=300)
        {
            System.out.println(b*5);
        }
        else if(b>300)
        {
            System.out.println(b*10);
        }
        else
        {
            System.out.println((b*10)+20);
        }
    }
}
