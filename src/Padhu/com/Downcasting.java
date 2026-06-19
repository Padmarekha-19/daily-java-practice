package Padhu.com;
public class Downcasting extends Upcasting{
	int s=20;
	public static void main(String[] args) {

			
				Upcasting u=new Downcasting();
				System.out.println("I am Parent state:"+u.n);
				Downcasting d=(Downcasting)u;
				System.out.println("I am Child state:"+d.s);
				

			
	}
	


}
