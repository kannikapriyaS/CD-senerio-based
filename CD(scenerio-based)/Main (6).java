//Q6.Write a java program to check pass/fail based on marks (marks ≥ 35 = pass).
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int student=sc.nextInt();
    if(student>=35){
        System.out.println("pass");
    }
    
    else{
        System.out.println("fail");
    }
}
}
