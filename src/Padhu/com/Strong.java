package Padhu.com;
import java.util.Scanner;
public class Strong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
     if(isStrong(n)) {
    	 System.out.println("Strong number");
     }
     else {
    	 System.out.println("Better luck next time");
     }
	}
	public static boolean isStrong(int n) {
		int temp=n;
		int sum=0;
		while(n!=0) {
			int rem=n%10;
			sum=sum+fact(rem);
			n=n/10;
		}
		//System.out.println(sum);
		if(sum==temp) {
			return true;
		}
		return false;
	}
	public static int fact(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
		fact=fact*i;
		}
		//System.out.println(fact);
		return fact;
	}

}
