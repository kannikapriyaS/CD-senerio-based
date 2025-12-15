//Q3.Write a java Program to check whether a person is eligible for senior citizen benefits (age ≥ 60)
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    if(a>=60){
        System.out.println("eligible for senior citizen benefits");
    }
    else{
        System.out.println("not elibile");
    }
}
}
