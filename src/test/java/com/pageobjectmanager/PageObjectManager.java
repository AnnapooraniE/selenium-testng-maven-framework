package com.pageobjectmanager;

import com.pageobjectmodel.java.AddressPage;
import com.pageobjectmodel.java.CheckOutPage;
import com.pageobjectmodel.java.LoginPage;
import com.pageobjectmodel.java.SearchPage;
import com.pageobjectmodel.java.YouTubePage;
import com.utility.FileReaderManager;
import com.utility.ReadExcelData;

public class PageObjectManager {
	
	private LoginPage loginPage;
	private FileReaderManager fileReaderManager;
	private SearchPage searchPage;
	private CheckOutPage checkOutPage;
	private AddressPage addressPage;
	private YouTubePage youTubePage;
	private ReadExcelData readExcelData;
	
	
	

	public ReadExcelData getReadExcelData() {
		if(readExcelData == null) {
			readExcelData = new ReadExcelData();
		}
		return readExcelData;
	}

	public YouTubePage getYouTubePage() {
		if(youTubePage == null) {
			youTubePage = new YouTubePage();
		}
		return youTubePage;
	}

	public AddressPage getAddressPage() {
		if(addressPage == null) {
			addressPage = new AddressPage();
		}
		return addressPage;
	}

	public CheckOutPage getCheckOutPage() {
		if(checkOutPage == null) {
			checkOutPage = new CheckOutPage();
		}
		return checkOutPage;
	}

	public SearchPage getSearchPage() {
		if(searchPage==null) {
			searchPage = new SearchPage();
		}
		return searchPage;
	}

	private static PageObjectManager pageObjectManager;
	
	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}

	public FileReaderManager getFileReaderManager() {
		if(fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;
	}

	
	public static PageObjectManager getPageObjectManager() {
		if(pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}

	}