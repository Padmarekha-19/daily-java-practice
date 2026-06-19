package Padhu.com;
import java.util.*;
public class Driver {
	public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.println("Press 1:");
  System.out.println("Press 2:");
  System.out.println("Press 3:");
 int choice=sc.nextInt();
 Cab c=null;
 switch(choice) {
 case 1:{
	 c=new Mini();
	 break;
 }
 case 2:{
	 c=new Sedan();
	 break;
 }
 case 3:{
	 c=new Lux();
	 break;
 }
 default:
 {
	 System.out.println("Enter a valid number");
 }
 
 }
 
	 System.out.println("Address:"+c); 
	}
}
class Cab{
	Cab(){
		System.out.println("Cab Booked!");
	}
}
class Mini extends Cab
{
	int price=100;
	Mini(){
		System.out.println("Mini Booked");
	}
}
class Sedan extends Cab
{
	int price=1000;
	Sedan(){
		System.out.println("Sedan Booked");
	}
}
class Lux extends Cab
{
	int price=10000;
	Lux(){
		System.out.println("Lux Booked");
	}
}
