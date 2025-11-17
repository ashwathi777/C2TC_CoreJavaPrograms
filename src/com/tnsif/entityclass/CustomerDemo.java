package com.tnsif.entityclass;

public class CustomerDemo {

	public static void main(String[] args) {
		
		Customer c1=new Customer();
		c1.setId(77);//new Customer() is call function
		c1.setCname("Lin");
		c1.setCity("Germany");
		
		System.out.println(c1);
		
		Customer c2=new Customer();
		c2.setId(78); 
		c2.setCname("Chloe");
		c2.setCity("Paris");
		System.out.println(c2);
	}

}
