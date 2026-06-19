package Part3;

public class Demo implements Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d=new Demo();
		d.get_m1();

	}

}
interface Test{
	private void m1() {
		System.out.println("I Love Java");
	}
	default void get_m1() {
		m1();
	}
}
