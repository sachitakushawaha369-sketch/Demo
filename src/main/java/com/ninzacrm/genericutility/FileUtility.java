package com.ninzacrm.genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import net.bytebuddy.asm.Advice.Return;

public class FileUtility {
	public String toGetDataFromProperties(String Key) throws IOException {
		
		FileInputStream fis= new FileInputStream("./src/test/resources/ninzacrm.properties");
		Properties pObj =new Properties();
		pObj.load(fis);
		
		String Value =pObj.getProperty(Key);
		
		return Value;
		
		
		
		
	}
	
     
}
