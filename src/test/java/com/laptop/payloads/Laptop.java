package com.laptop.payloads;

import java.util.Map;

public class Laptop {
	
	String name;
	Map<String,Object> data;
	Laptop() {};
	public Laptop(String name,Map<String,Object> data)
	{
		this.name = name;
		this.data=data;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Map<String, Object> getData() {
		return data;
	}
	public void setData(Map<String, Object> data) {
		this.data = data;
	}
	
	
	

}
