package Padhu.com;
import java.util.Scanner;
public class Perfect {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n==Sumfactors(n)) {
	System.out.println("Perfect number");	}
else {
	System.out.println("Not Perfect number");
}
	}
	public static int Sumfactors(int n) {
		int sum=0;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		System.out.println(sum);
		return sum;
	}

}
