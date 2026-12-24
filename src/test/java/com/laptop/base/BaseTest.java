package com.laptop.base;

import org.testng.annotations.BeforeClass;

import com.laptop.utilities.ConfigReader;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseTest {
	protected static RequestSpecification spec;
	
	@BeforeClass
	public void BaseClass() {
	String url = ConfigReader.geturl();
	{
		 spec = new RequestSpecBuilder()
				                    .setBaseUri(url)
				                    .setContentType(ContentType.JSON)
				                    .build();
	}

}
}
