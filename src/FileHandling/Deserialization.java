package FileHandling;

import java.io.File;
import java.io.FileInputStream;
//import java.io.FileNotFoundException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Deserialization  {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        File f1=new File("D:\\java\\fileHandling\\data2.txt");
        
			FileInputStream fis = new FileInputStream(f1);
			 ObjectInputStream ois=new  ObjectInputStream(fis);
			 Student s=(Student)ois.readObject();
			 System.out.println(s);
			 ois.close();
			 fis.close();
			 System.out.println("Done");
		
        
        
	}

}
