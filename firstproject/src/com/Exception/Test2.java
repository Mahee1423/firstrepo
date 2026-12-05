package com.Exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Test2 {

	public static void main(String[] args) throws Exception {
		File f=new File("D:\\mahee\\mahee\\New folder\\mahe.txt");
		
		
		try {
			FileReader fr = new FileReader(f);
			try {
				int i=fr.read();
				while(i!=-1) {
					System.out.print((char)i);
					i=fr.read();
					Thread.sleep(500);
				}
				
			} catch (IOException e) {
				
				e.printStackTrace();
			}
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		

	}

}
