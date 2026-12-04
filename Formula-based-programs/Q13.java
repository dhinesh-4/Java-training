package Formula_Based;

import java.util.Scanner;

public class Q13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int l = sc.nextInt();
		int w = sc.nextInt();
		int h = sc.nextInt();
		System.out.println(2*(l*w+l*h+w*h));
		System.out.println(l*w*h);
		
	}

}
