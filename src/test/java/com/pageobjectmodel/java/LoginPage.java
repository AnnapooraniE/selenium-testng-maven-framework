package com.pageobjectmodel.java;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base implements LoginPageInterfaceElements{
	
	@FindBy(xpath = login_xpath)
	private WebElement login;
	
	@FindBy(id = userName_id)
	private WebElement username;
	
	@FindBy(css = passWord_css)
	private WebElement password;
	
	@FindBy(xpath = signin_xpath)
	private WebElement signin;
	
	@FindBy(id = title_id)
	private WebElement title;
	
	public LoginPage() {
	PageFactory.initElements(driver, this);
	
	}
	
	public void validLogin() throws InterruptedException {
		 clickOnElement(login);
		 implicitWait(10);
		 passInput(username, PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("username"));
		 passInput(password, PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("password"));
		 clickOnElement(signin);
		 Thread.sleep(3000);
		 fetchText(title);
		 screenshot();

	}

}
