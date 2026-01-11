package com.pageobjectmodel.java;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.YoutubeInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ReadExcelData;

public class YouTubePage extends Base implements YoutubeInterfaceElements {
	
	@FindBy(xpath = youTube_xpath)
	private WebElement youtube;
	
	@FindBy(xpath = search_xpath)
	private WebElement search;
	
	public YouTubePage() {
		PageFactory.initElements(driver, this);
		
	}
	
	public void YouTubeSearch () throws InterruptedException {
		passInput(youtube, PageObjectManager.getPageObjectManager().getReadExcelData().getParticularCellData(1, 1));
		clickOnElement(search);
		screenshot();
	}
	
}
