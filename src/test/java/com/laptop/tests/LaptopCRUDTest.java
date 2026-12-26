package com.laptop.tests;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.laptop.Endpoints.LaptopEndpoints;
import com.laptop.base.BaseTest;
import com.laptop.payloads.Laptop;
import com.laptop.utilities.APIUtils;

import io.restassured.response.Response;

//Checking Jenkins automatic build trigger
public class LaptopCRUDTest extends BaseTest {
	private static String id;
	@Test(priority=1)
	public static void CreateLaptop()
	{
		
		Laptop createrequest = new Laptop("Dell Inspiron 15",Map.of("year",2026,"price",65000,"processor","Intel Core i5","ram","16GB","storage","512GB SSD"));
		System.out.println(createrequest);
		Response create = LaptopEndpoints.create(spec,createrequest);
		System.out.println(create.then().log().all());
		Assert.assertEquals(create.getStatusCode(),200);
		Assert.assertEquals(create.jsonPath().getString("name"), "Dell Inspiron 15");
		id = APIUtils.extractId(create,"id");
		System.out.println("create success and id is printed");
		System.out.println(id);
		
	}
	@Test(priority=2)
	public static void getLaptop()
	{
		
		//Laptop createrequest = new Laptop("Dell Inspiron 15",Map.of("year",2026,"price",65000,"processor","Intel Core i5","ram","16GB","storage","512GB SSD"));
		Response get = LaptopEndpoints.get(spec,id);
		System.out.println(get.then().log().all());
		Assert.assertEquals(get.getStatusCode(),200);
		Assert.assertEquals(get.jsonPath().getString("name"), "Dell Inspiron 15");
		String id = APIUtils.extractId(get,"id");
		System.out.println("get success and id is printed");
		System.out.println(id);
		
	}
	@Test(priority=3)
	public static void updateLaptop()
	{
		
		Laptop updaterequest = new Laptop("Lenevo Inspiron 15",Map.of("year",2026,"price",65000,"processor","Intel Core i5","ram","16GB","storage","512GB SSD"));
		Response update = LaptopEndpoints.update(spec,updaterequest,id);
		System.out.println(update.then().log().all());
		Assert.assertEquals(update.getStatusCode(),200);
		Assert.assertEquals(update.jsonPath().getString("name"), "Lenevo Inspiron 15");
		id = APIUtils.extractId(update,"id");
		System.out.println("update success and id is printed");
		System.out.println(id);
		
	}
	@Test(priority=4)
	public static void deleteLaptop()
	{
		
		//Laptop deleterequest = new Laptop("Lenevo Inspiron 15",Map.of("year",2026,"price",65000,"processor","Intel Core i5","ram","16GB","storage","512GB SSD"));
		Response delete = LaptopEndpoints.delete(spec,id);
		System.out.println(delete.then().log().all());
		Assert.assertEquals(delete.getStatusCode(),200);
		//Assert.assertEquals(delete.jsonPath().getString("name"), "Dell Inspiron 15");
		id = APIUtils.extractId(delete,"id");
		System.out.println("delete success and id is printed");
		System.out.println(id);
		
	}
	
}
