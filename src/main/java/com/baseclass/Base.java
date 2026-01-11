package com.baseclass;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base {
	
	public static WebDriver driver;
	
	protected static WebDriver launchBrowser(String browserName) {
		try {
			if(browserName.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			}else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			driver.manage().window().maximize();
		} catch (Exception e) {
		Assert.fail("Error Occured : Launch Browser");
		}
		return driver;
	}
	
	protected static void getUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
		Assert.fail(" Error Occured : Get Url ");
		}
	}
	
	protected static void passInput(WebElement element, String input){
		try {
			element.sendKeys(input);
		} catch (Exception e) {
		Assert.fail("Error Occured : Pass Input");
	    }
	}
	
	protected static void clickOnElement(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
		Assert.fail("Error Occured : ClickOnElement");
		}
	}
	
	protected static void browserTermination() {
		try {
			driver.quit();
		} catch (Exception e) {
		Assert.fail("Error Occured : BrowserTermination");
		}
		
	}
	
	protected static void closeTab() {
		try {
			driver.close();
		} catch (Exception e) {
		Assert.fail("Error Occured : CloseTab");
		}
		
	}
	protected static void navigationTo(String url) {
		try {
			driver.navigate().to(url);
		} catch (Exception e) {
		Assert.fail("Error Occured : NavigationTo");
		}
	}
	protected static void navigationForward() {
		try {
			driver.navigate().forward();
		} catch (Exception e) {
		Assert.fail("Error Occured : forward");
		}
	}
	protected static void navigationBackward() {
		try {
			driver.navigate().back();
		} catch (Exception e) {
		Assert.fail("Error Occured : backward");
		}
	}
	protected static void refresh() {
		try {
			driver.navigate().refresh();
		} catch (Exception e) {
		Assert.fail("Error Occured : refresh");
		}
	}
	
	protected static void selectOptions(WebElement element,String type,String value) {
		try {
			Select select = new Select(element);
			if(type.equalsIgnoreCase("visibletext")) {
				select.selectByVisibleText(value);
			}
			else if(type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			}
			else if(type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			}
		} catch (Exception e) {
		Assert.fail("Error Occured : SelectOptions");
		}

	}
	
	protected static void deselectOptions(WebElement element,String type,String value) {
		try {
			Select select = new Select(element);
			if(type.equalsIgnoreCase("visibletext")) {
				select.deselectByVisibleText(value);
			}
			else if(type.equalsIgnoreCase("index")) {
				select.deselectByIndex(Integer.parseInt(value));
			}
			else if(type.equalsIgnoreCase("value")) {
				select.deselectByValue(value);
			}
		} catch (Exception e) {
		Assert.fail("Error Occured : DeSelectOptions");
		}
		
	}
	
	protected static void launchTitle() {
		try {
			String title=driver.getTitle();
			System.out.println(title);
			
		} catch (Exception e) {
		Assert.fail("Error Occured : Launch Title");
		}
	}
	
	protected static void currentUrl() {
		try {
			String title=driver.getCurrentUrl();
			System.out.println(title);
			
		} catch (Exception e) {
		Assert.fail("Error Occured : Current Url");
		}
	}
	
	protected static void textAlert() {
		try {
			Alert alert=driver.switchTo().alert();
			String text = alert.getText();
			System.out.println(text);
			
		} catch (Exception e) {
		Assert.fail("Error Occured : Text Alert");
		}
	}

	protected static void statusOfElements(WebElement element, String type) {
		try {
			if(type.equalsIgnoreCase("selected")) {
				boolean selected = element.isSelected();
				System.out.println(selected);
			}
			else if(type.equalsIgnoreCase("enabled")) {
				boolean enabled = element.isEnabled();
				System.out.println(enabled);
			}
			else if(type.equalsIgnoreCase("displayed")) {
				boolean displayed = element.isDisplayed();
				System.out.println(displayed);
			}
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : STATUS OF ELEMENTS");
		}
	}
	
	protected static void simpleAlert() {
		try {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : SIMPLE ALERT");
		}
	}
	
	protected static void confirmAlert(String text) {
		try {
			Alert alert = driver.switchTo().alert();
			if(text.equalsIgnoreCase("accept")) {
				alert.accept();
			}
			else if(text.equalsIgnoreCase("dismiss")){
				alert.dismiss();
			}
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : CONFIRM ALERT");
		}
	}
	
	protected static void promptAlert(String value) {
		try {
			Alert alert = driver.switchTo().alert();
			alert.sendKeys(value);
			alert.accept();
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : PROMPT ALERT");
		}
	}
	
	protected static void alertText() {
		try {
			Alert alert = driver.switchTo().alert();
			String text = alert.getText();
			System.out.println(text);
			alert.accept();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : FETCH TEXT");
		}
	}
	
	protected static void fetchText(WebElement element) {
		try {
			String text = element.getText();
			System.out.println(text);
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : FETCH TEXT");
		}
	}
	
	protected static void mouseRightClickOnElement(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.contextClick(element).perform();
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOUSE RIGHT CLICK");
		}
	}
	
	protected static void mouseClickOnElement(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.click(element).perform();
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOUSE CLICK");
		}
	}
	
	protected static void mouseDoubleClickOnElement(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.doubleClick(element).perform();
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOUSE DOUBLE CLICK");
		}
	}
	
	protected static void mouseDragAndDrop(WebElement source, WebElement target) {
		try {
			Actions act = new Actions(driver);
			act.dragAndDrop(source, target).perform();
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOUSE DRAG AND DROP");
		}
	}
	
	protected static void mouseMove(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.moveToElement(element).perform();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOVE TO ELEMENT");
		}
	}
	
	protected static void mouseClickAndHold(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.clickAndHold(element).perform();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : CLICK AND HOLD");
		}
	}
	
	protected static void mouseRelease(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.release(element).perform();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOUSE RELEASE");
		}
	}
	
	protected static void mouseScroll(WebElement element) {
		try {
			Actions act = new Actions(driver);
			act.scrollToElement(element).perform();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : MOUSE SCROLL");
		}
	}
	
	protected static void implicitWait(long seconds) {
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : IMPLICIT WAIT");
		}
	}
	
	protected static void explicitWait(WebElement element ,String input, long seconds) {
		try {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		if(input.equalsIgnoreCase("visibilityof")) {
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		else if(input.equalsIgnoreCase("Invisibilityof")) {
			wait.until(ExpectedConditions.invisibilityOf(element));
		}
	
		else if(input.equalsIgnoreCase("ElementIsClickable")) {
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
//		else if(input.equalsIgnoreCase("ElementLocated")) {
//			wait.until(ExpectedConditions.alert
//		}
		
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : EXPLICIT WAIT");
		}
	}
	protected static void alertExplicitWait(long seconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.alertIsPresent());
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : ALERT EXPLICIT WAIT");
		}
	}
	
	protected static void frameIndex(int index) {
		try {
			driver.switchTo().frame(index);
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : FRAME INDEX");
		}
	}
	
	protected static void frameIdOrName(String value) {
		try {
			driver.switchTo().frame(value);
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : FRAME ID OR NAME");
		}
	}
	
	protected static void frameByElement(WebElement element) {
		try {
			driver.switchTo().frame(element);
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : FRAME BY WEBELEMENT");
		}
	}
	
	protected static void parentFrame() {
		try {
			driver.switchTo().parentFrame();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : PARENT FRAME");
		}
	}
	
	protected static void defaultFrame() {
		try {
			driver.switchTo().defaultContent();
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : DEFAULT CONTENT");
		}
	}
	
	protected static void windowHandle(int num) {
		try {
			List<String> allWindow = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(allWindow.get(num));
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : WINDOW HANDLING");
		}
	}
	
	protected static void clickByJS(WebElement element) {
		try {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", element);
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : CLICK BY JAVASCRIPT");
		}
	}
	
	protected static void scrollUp(int range) {
		try {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,-range);");
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : SCROLL UP");
		}
	}
	
	protected static void scrollDown(int range) {
		try {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,+range);");
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : SCROLL DOWN");
		}
	}
	
	protected static void screenshot() {
		try {
			Date currentdate = new Date();
			String replace = currentdate.toString().replace(" ", "").replace(":", "");
			File ts = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(ts, new File(".//Screenshot"+replace+".png"));
			
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : SCREEN SHOT");
		}

	}
	
}
	
	