package com.testng;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import com.baseclass.Base;

public class CrossBrowserTesting extends Base{
	
	@Test
	private void firefoxBrowser() {
		launchBrowser("firefox");
		getUrl("https://www.google.com/");
		System.out.println("BROWSER ID :"+ Thread.currentThread().getId());
		browserTermination();	
	}

	@Test
	private void chromeBrowser() {
		launchBrowser("chrome");
		getUrl("https://www.google.com/");
		System.out.println("BROWSER ID :"+ Thread.currentThread().getId());
		browserTermination();	
	}
	
	@Ignore
	@Test
	private void edgeBroswer() {
		launchBrowser("edge");
		getUrl("https://www.google.com/");
		System.out.println("BROWSER ID :"+ Thread.currentThread().getId());
		browserTermination();	
	}
	
	
}
