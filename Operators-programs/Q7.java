package Operators;
import java.util.Scanner;
public class Q7 {
	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	a=a+b;
	b=a-b;
	a=a-b;
	System.out.print(a+" "+b);
}
