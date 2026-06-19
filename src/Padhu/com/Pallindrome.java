
package Padhu.com;
import java.util.*;
public class Pallindrome {
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 int n=sc.nextInt();
	 if(isPallindrome(n)) {
		 System.out.println("It is a Pallindrome");
	 }
	 else {
		 System.out.println("It is not a Pallindrome");
	 }
 }
 public static boolean isPallindrome(int n) {
	 int temp=n;
	 int rev=0;
	 while(n!=0) {
		 int rem=n%10;
		 rev=rev*10+rem;
		 n=n/10;
	 }
	 if(temp==rev) {
		 return true;
	 }
	 return false;
 }
}
