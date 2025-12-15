//Q11.Write a java program to apply % of discount based on purchase amount.
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int rs=sc.nextInt();
    if(rs>=5000)
    {
        System.out.println(rs-((rs*50)/100));
    }
    else if(rs>=2000 && rs<5000)
    {
        System.out.println(rs-((rs*20)/100));
    }
    else if(rs>=1000 && rs<2000)
    {
        System.out.println(rs-((rs*10)/100));
    }
    else
    {
        System.out.println("No discount");
    }
    sc.close();
}
}

