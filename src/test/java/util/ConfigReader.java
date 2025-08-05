package util;

import java.util.Properties;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class ConfigReader 
{
	public String config(String value) throws IOException
	{
		Properties p = new Properties();
		
		String path = "Config/CucumberConfig.properties";

	    InputStream input = getClass().getClassLoader().getResourceAsStream(path);
	
	    if (input == null) 
	    {
	        throw new FileNotFoundException("Property file '" + path + "' not found in the classpath");
	    }
		p.load(input);
		String value1=p.getProperty(value);
		System.out.println(value1);
		return value1;
		
	}

}
