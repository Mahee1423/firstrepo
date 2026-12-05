package com.FileIo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileTask1 {

	public static void main(String[] args) {
		
		try {
		File f=new File("C:\\Users\\asus\\Desktop\\swathi\\mahee.txt");
//			f.createNewFile();
			FileReader fr=new FileReader(f);
			BufferedReader br=new BufferedReader(fr);
			String st=br.readLine();
			while(st!=null) {
				System.out.println(st);
				st=br.readLine();
			}
			
			} catch (IOException e) {
				System.out.println("filenot found exception");
		        e.printStackTrace();
		}
		
	}

}
