package FileHandling;

import java.io.BufferedReader;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Reader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f1=new File("D:\\Java\\FileHandling\\info.txt");
		File f2=new File("D:\\Java\\FileHandling\\data1.txt");
		
		try{
			FileReader fr=new FileReader(f1);
			BufferedReader br=new BufferedReader(fr);
			PrintWriter out = new PrintWriter(f2);
			try {
				String l=br.readLine();
				while(l!=null) {
					out.println(l);
					l=br.readLine();
				}
				out.flush();
				System.out.println("Done!");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

	}

}
