package Padhu.com;
import java.util.Scanner;
public class Neon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(isNeon(n)) {
        	System.out.println("Is a neon number");
        }
        else {
        	System.out.println("Is not  a neon number");
        }
	}
public static boolean isNeon(int n) {
	int sq=n*n;
	int sum=0;
	while(sq!=0) {
		int rem=sq%10;
		 sum=sum+rem;
		sq=sq/10;
	}
	if(sum==n) {
		return true;
	}
	return false;
}
}
