package com.laptop.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	public static String geturl()
	{
		String override = System.getProperty("base.url");
		if(override!=null && !override.isBlank()) return override;

		
		Properties property = new Properties();
		try(InputStream stream = ConfigReader.class.getClassLoader()
				.getResourceAsStream("config.properties"))
				{   
			if(stream == null) throw new IllegalStateException("Cannot find properties file");
	        property.load(stream);
	    String url = property.getProperty("base.url");
	    if(url == null || url.isBlank()) System.out.println("Url is null");
        return url.trim();
		}catch(IOException ex)
	    {
			   throw new IllegalStateException(
		                "Exception occurred while reading properties file",
		                ex);
	    }
		
		
	}
}
