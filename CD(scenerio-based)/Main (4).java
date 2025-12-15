//Q4.Write a java program to display mobile Battery Check – "Low Battery", "50% Consumed", or "Battery Full".
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    if(a<=20){
        System.out.println("low battery");
    }
    else if (a==50){
        System.out.println("50% Consumed");
    }
    else{
        System.out.println("battery full");
    }
}
}
