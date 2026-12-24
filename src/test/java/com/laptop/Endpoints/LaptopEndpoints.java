package com.laptop.Endpoints;

import static io.restassured.RestAssured.given;

import com.laptop.payloads.Laptop;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LaptopEndpoints {
	
	public static Response create(RequestSpecification spec,Laptop payload)
	{
		
		return given().spec(spec).body(payload).when().post("/objects");
				
	}
	public static Response get(RequestSpecification spec,String id)
	{
		return given().spec(spec).pathParam("id",id).when().get("/objects/{id}");
				
	}
	public static Response update(RequestSpecification spec,Laptop payload,String id)
	{
		return given().spec(spec).body(payload).pathParam("id",id).when().put("/objects/{id}");
				
	}
	
	public static Response delete(RequestSpecification spec,String id)
	{
		return given().spec(spec).pathParam("id",id).when().delete("/objects/{id}");
				
	}

}
