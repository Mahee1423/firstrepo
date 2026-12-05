package com.Exception;

import java.io.File;
import java.io.IOException;

public class Test1 {

	public static void main(String[] args) {
		File f=new File("D:\\mahee\\mahee\\New folder\\mahe.txt");
		
		try {
			f.createNewFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
