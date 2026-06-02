import java.util.Scanner;
public class passfail {
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("first number:");
int marks = sc.nextInt();
if (marks>=40){
System.out.println("Pass");
}
else{
System.out.println("Fail");
}
}}
