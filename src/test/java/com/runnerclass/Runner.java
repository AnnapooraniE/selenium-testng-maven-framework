package com.runnerclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.baseclass.Base;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ReadExcelData;

public class Runner extends Base {
	
	public static void main(String[]args) throws InterruptedException {
		launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("browser"));
		getUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		PageObjectManager.getPageObjectManager().getSearchPage().addToCart();
		PageObjectManager.getPageObjectManager().getCheckOutPage().checkOut();
		PageObjectManager.getPageObjectManager().getAddressPage().purchase();
	}

	}

