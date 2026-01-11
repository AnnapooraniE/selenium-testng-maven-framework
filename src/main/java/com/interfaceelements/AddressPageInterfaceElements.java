package com.interfaceelements;

public interface AddressPageInterfaceElements {
	
	String name_id = "name";
	
	String country_xpath = "//input[@id='country']";
	
	String city_css = "input#city";
	
	String creditCard_id = "card";
	
	String month_id = "month";
	
	String year_id = "year";
	
	String purchase_xpath = "//button[text()='Purchase']";
	
	String ok_xpath = "//button[text()='OK']";
	
	String orderdetails_xpath = "//p[contains(@class,'lead text')]";
	
	String message_xpath = "//h2[contains(text(),'Thank you')]";

}
