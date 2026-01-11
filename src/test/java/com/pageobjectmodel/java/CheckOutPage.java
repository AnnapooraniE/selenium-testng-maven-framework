package com.pageobjectmodel.java;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.CheckoutInterfaceELements;

public class CheckOutPage extends Base implements CheckoutInterfaceELements{
	
	@FindBy(linkText = cart_linkText)
	private WebElement cart;
	
	@FindBy(xpath = placeOrder_xpath)
	private WebElement placeOrder;
	
	public CheckOutPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void checkOut() throws InterruptedException {
		clickOnElement(cart);
		Thread.sleep(2000);
		screenshot();
		clickOnElement(placeOrder);
		
	}
	

}
