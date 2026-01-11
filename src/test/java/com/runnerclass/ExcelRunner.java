package com.runnerclass;

import org.openqa.selenium.By;

import com.baseclass.Base;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ReadExcelData;

public class ExcelRunner extends Base{
	
	public static void main(String[] args) throws InterruptedException {
		launchBrowser("chrome");
		getUrl("https://www.youtube.com//");
	    PageObjectManager.getPageObjectManager().getYouTubePage();
	    PageObjectManager.getPageObjectManager().getSearchPage();
		
	}

	

	
	
}
