//Q5.Write a java program to check if temperature is above 100 (fever check).
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    if(a>=100){
        System.out.println("fever");
    }
    
    else{
        System.out.println("normal");
    }
}
}
