package FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Student implements Serializable {
	int sid;
	String name;
	int age;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(19,"padhu",21);
		File f1=new File("D:\\Java\\FileHandling\\data2.txt");
		//File f2=new File("D:\\Java\\FileHandling\\data3.txt");

		try {
			FileOutputStream fos=new FileOutputStream(f1);
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			oos.writeObject(s1);
			System.out.println("Serialization done!");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
   	}

	
	public Student(int sid, String name, int age) {
		super();
		this.sid = sid;
		this.name = name;
		this.age = age;
	}

}
