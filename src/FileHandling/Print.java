package FileHandling;

import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Print {
	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id : ");
		int sid=sc.nextInt();
		System.out.println("Enter age : ");
		int age=sc.nextInt();
		System.out.println("Enter num : ");
		long num=sc.nextLong();
		sc.nextLine();
		System.out.println("Enter name : ");
		String name=sc.nextLine();
		
	
		File f1=new File("D:\\Java\\FileHandling\\info.txt");
		
		try (PrintWriter out = new PrintWriter(f1))//try with resources it will  close automatically
		{

		    out.println(sid);
		    out.println(age);
		    out.println(num);
		    out.println(name);
		    System.out.println("Done!!");
//if it is not specified as resources we need to use [out.close()] ,in that case the data can be flushed into the file...
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("Better luck next Time");
		}
	}

}
