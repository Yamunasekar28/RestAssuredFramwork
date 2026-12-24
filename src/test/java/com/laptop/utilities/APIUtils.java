package com.laptop.utilities;

import io.restassured.response.Response;
import io.restassured.specification.ResponseSpecification;

public class APIUtils {
	
	public static String extractId(Response response, String jsonpath)
	{
		String id = response.jsonPath().getString(jsonpath);
		if(id == null)
		{
		 System.out.println("Id is null");
		}
		
		return id;
		
	}
	
	public static void PrintResponse(Response response, String jsonpath)
	{
		int id = response.getStatusCode();
		String body = response.asPrettyString();
		System.out.println("statuscode" + id);
		System.out.println("body" +  body);
	}


}
