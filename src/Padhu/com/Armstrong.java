package Padhu.com;
import java.util.Scanner;
public class Armstrong {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int d_c=count(n);
	if(isArmstrong(n,d_c)) {
		System.out.print("true");
	}
	else {
		System.out.print("false");
	}
  }
  public static int count(int n) {
	  int count=0;
	  while(n!=0) {
		  n=n/10;
		  count++;
	  }
	 // System.out.println(count);
	  return count;
  }
  public static int power(int b,int e) {
	  int power=1;
	  for(int i=1;i<=e;i++) {
		  power=power*b;
	  }
	  return power;
  }
  public static boolean isArmstrong(int n,int c) {
	  int sum=0;
	  int temp=n;
	  while(n!=0) {
		  int rem=n%10;
		  sum=sum+power(rem,c);
		  n=n/10;
	  }
	 // System.out.println(sum);
	  if(sum==temp) {
		  return true;
	  }
	  return false;
  }
}
