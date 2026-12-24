package com.laptop.dataproviders;

import org.testng.annotations.DataProvider;

public class LaptopDataProvider {
	
	@DataProvider(name = "devices")
	public final Object[][] devices()
	{
		return new Object[][] {
            {"HP Pavilion", 2026,65000,"Intel Core i5","16GB","512GB SSD"},

            {"Dell Axes", 2027,75000,"Intel Core i7","36GB","5102GB SSD"},


            {"Acer pampers", 2028,85000,"Intel Core i8","56GB","712GB SSD"},

			
				};
	}
}