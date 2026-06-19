package Part3;

import java.util.Arrays;

public class Book implements Comparable{
	int price;
	String name;
    public static void main(String[] args) {	
        	Book[] b=new Book[4];
        	b[0]=new Book(4000,"Sql");
        	b[1]=new Book(5000,"Java");
        	b[2]=new Book(1000,"HTML");
        	b[3]=new Book(3000,"JS"); 
        Arrays.sort(b);
        System.out.println(Arrays.toString(b));
        
  }
	
	public Book(int price, String name) {
			super();
			this.price = price;
			this.name = name;
		}
	
	public int compareTo(Object o) {
		Book b=(Book) o;
		return this.price-b.price;
	}
	public String toString() {
		
		return "Price of Book is:"+price+" Name of the Book:"+name;
	}
	public boolean equals(Object o) {
		Book b=(Book)o;
		return this.price==b.price;
	}
}
