package test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.testng.annotations.Test;

public class ReadTextAndCSVFile {

	@Test
	public void readTextAndCSVFile() throws IOException {
		
		File file = new File("dataFiles");
	//	File file1 = new File(file,"AbcFile.text");
		File file1 = new File(file,"AbcdFile.csv");
		
		if(!file.exists()) {
			file.mkdir();
			
			if (!file1.exists()) {
				file1.createNewFile();
			}
		}
			
	// To read Text file or CSV File	
		FileInputStream ip = new FileInputStream(file1);
		int a= ip.read();
		
		while(a!=-1){
			System.out.print((char) a);
			a= ip.read();
		}
			ip.close();
	}

}
