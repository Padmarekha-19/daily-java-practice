package FileHandling;
//import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
//import java.util.*;
public class Info {

	public static void main(String[] args) {
	
		
			File f1=new File("D:\\Java\\FileHandling\\data4.txt");
			
		try {
			FileWriter fw=new FileWriter(f1);
			BufferedWriter bw=new BufferedWriter(fw);
			bw.write("Hello");
			bw.flush();
			System.out.println("Done!!");
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}
   
}
