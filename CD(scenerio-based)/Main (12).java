//Q12.Write a java program to show weather condition (cold, pleasant, hot, heatwave) based on temperature.
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int temp = sc.nextInt();
    
    if(temp==20){
        System.out.println("pleasant");
    }
    else if(temp<=18){
        System.out.println("cold");
    }
    else if(temp<=35){
        System.out.println("hot");
    }
    else if(temp>=40){
        System.out.println("heatwave");
    }
}
}

