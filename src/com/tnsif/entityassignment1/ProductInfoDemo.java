package com.tnsif.entityassignment1;

public class ProductInfoDemo {
	public static void main(String[] args) {
		
		ProductInfo p1=new ProductInfo();
		p1.setId(301);
		p1.setName("Range Rover Vogue");
		p1.setPrice(1_50_00_000.00);
		p1.setBrand("Range Rover");
		p1.setColour("Santorini Black");
		System.out.println(p1);
		
		ProductInfo p2=new ProductInfo();
		p2.setId(302);
		p2.setName("Porsche 911 Carrera");
		p2.setPrice(2_50_00_000.00);
		p2.setBrand("Porsche");
		p2.setColour("Obsidian Black");
		System.out.println(p2);
		
		ProductInfo p3=new ProductInfo();
		p3.setId(303);
		p3.setName("Bugatti Chiron");
		p3.setPrice(35_00_00_000.00);
		p3.setBrand("Bugatti");
		p3.setColour("Blue Racing");
		System.out.println(p3);	
	}
	

}
