package Advance;
@FunctionalInterface

public interface Test {
	
	public abstract void m1();

}
 class Execute {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t1 = () ->{
         System.out.println("Hii");
	};
	t1.m1();

}
 }
