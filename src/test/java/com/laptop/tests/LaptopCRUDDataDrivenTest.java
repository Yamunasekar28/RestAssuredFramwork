package com.laptop.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.laptop.Endpoints.LaptopEndpoints;
import com.laptop.base.BaseTest;
import com.laptop.dataproviders.LaptopDataProvider;
import com.laptop.payloads.Laptop;

import io.restassured.response.Response;

public class LaptopCRUDDataDrivenTest extends BaseTest {
	
	@Test(dataProvider= "devices", dataProviderClass = LaptopDataProvider.class)
	public static void LaptopCRUDDatadrivenTest(String name,Integer Year,Integer price,String processor,String ram,String storage)
	{
		
		Laptop createrequest = new Laptop(name,Map.of("year",Year,"price",price,"processor",processor,"ram",ram,"storage",storage));
		Response output = LaptopEndpoints.create(spec, createrequest);
		Assert.assertEquals(output.statusCode(), 200);
		
	}


}
