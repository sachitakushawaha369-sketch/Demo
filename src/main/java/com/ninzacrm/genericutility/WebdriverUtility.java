package com.ninzacrm.genericutility;


	import java.io.File;
	import java.io.IOException;
	import java.time.Duration;
	import java.util.Set;

	import org.openqa.selenium.*;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.*;

	import org.apache.commons.io.FileUtils;

	public class WebdriverUtility {

	    // Wait for element to be visible
	    public void waitForElementVisible(WebDriver driver, WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    // Click element
	    public void clickElement(WebElement element) {
	        element.click();
	    }

	    // Send text
	    public void sendText(WebElement element, String text) {
	        element.clear();
	        element.sendKeys(text);
	    }

	    // Dropdown select by visible text
	    public void selectByText(WebElement element, String text) {
	        Select select = new Select(element);
	        select.selectByVisibleText(text);
	    }

	    // Mouse hover
	    public void mouseHover(WebDriver driver, WebElement element) {
	        Actions act = new Actions(driver);
	        act.moveToElement(element).perform();
	    }

	    // Switch to frame
	    public void switchToFrame(WebDriver driver, WebElement frame) {
	        driver.switchTo().frame(frame);
	    }

	    // Switch to window by title
	    public void switchToWindow(WebDriver driver, String title) {
	        Set<String> windows = driver.getWindowHandles();
	        for (String win : windows) {
	            driver.switchTo().window(win);
	            if (driver.getTitle().contains(title)) {
	                break;
	            }
	        }
	    }

	    // Handle alert
	    public void acceptAlert(WebDriver driver) {
	        driver.switchTo().alert().accept();
	    }

	    // Take screenshot
	    public String takeScreenshot(WebDriver driver, String name) throws IOException {
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        String path = "./screenshots/" + name + ".png";
	        FileUtils.copyFile(src, new File(path));
	        return path;
	    }

	    // JavaScript click
	    public void jsClick(WebDriver driver, WebElement element) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();", element);
	    }
	}



