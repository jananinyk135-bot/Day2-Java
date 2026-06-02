import java.util.Scanner;
public class arithmetic {
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("first number:");
int a = sc.nextInt();
/*
a+=10;
System.out.println("Add " + a);
a-=10;
System.out.println("Sub " +a);
a*=10;
System.out.println("Multiply " +a);
a/=10;
System.out.println("Div " +a);
a%=10;
System.out.println("Modulus " +a);
System.out.println("original " +a);
System.out.println("increment " +(++a));
System.out.println("decrement " +(--a));
System.out.println("negative " +(-a));
*/
System.out.println("second number:");
int b = sc.nextInt();
int max = (a>b)?a:b;
System.out.println("largest no"+max);
/*
System.out.println("Bitwise operators");
System.out.println("AND " +(a&b));
System.out.println("OR " +(a|b));
System.out.println("XOR " +(a^b));
System.out.println("third number");
int c = sc.nextInt();
System.out.println("add "+(a+b));
System.out.println("sub "+(a-b));
System.out.println("multiply "+(a*b));
System.out.println("div "+(a/b));
System.out.println("modulus "+(a%b));
System.out.println("avg "+ ((a+b+c)/3));
*/
}}
/*
class relational{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
int b = sc.nextInt();
System.out.println("a<b "+(a<b));
System.out.println("a>b "+(a>b));
System.out.println("a==b "+(a==b));
}}
class logic{
public static void main(String args[]){
Scanner sc = new Scanner (System.in);
System.out.println("age ");
int a = sc.nextInt();
System.out.println("marks ");
int b = sc.nextInt();
System.out.println((a>=21) && (b>=50));
System.out.println((a>=21) || (b>=50));
System.out.println(!(a>=21) && (b>=50));
}}
*/