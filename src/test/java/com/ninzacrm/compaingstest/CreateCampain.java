package com.ninzacrm.compaingstest;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.ninzacrm.genericutility.ExcelUtility;
import com.ninzacrm.genericutility.ExcelUtilityCreate;

import pom.BaseClass;

public class CreateCampain extends BaseClass {

	

	/**

	 * launch the browser and enter username and password and check whether able to login or not
	 * @throws IOException 
	 * @throws InterruptedException 

	 */

	/*@Test

	public void toCreateCampaign() throws IOException, InterruptedException {
		Reporter.log("Create Method", true);
		
		pom.CreateCampain cp=new pom.CreateCampain(driver);
		cp.getCreatecampignbtn().click();
		
		Thread.sleep(3000);
		
		ExcelUtility eUtil=new ExcelUtility();
		//username =eUtil.toGetDataFromExcel("Module1",1,2);
		//password =eUtil.toGetDataFromExcel("module-1", 2, 5);
		

		
	    String cname = eUtil.toGetDataFromExcel("Module2", 0, 1);
		//String targetsize = eUtil.toGetDataFromExcel("Module2",2, 3);
		
		//pom.CreateCampain cp=new pom.CreateCampain(driver);
		//cp.getCreatecampignbtn().click();
		cp.getCname().sendKeys(cname);
		//cp.getTsize().sendKeys(targetsize);
		//cp.getCreatecampignbtn().click();
		
		CreateCampain.getCreatecampignbtn().click();

        Reporter.log("Campaign Created Successfully", true);
        */
        
        
        @Test
        public void toCreateCampaign() throws IOException, InterruptedException {

            Reporter.log("Create Method", true);

            pom.CreateCampain cp = new pom.CreateCampain(driver);
            Thread.sleep(3000);

            // Click + button
            cp.getCreatecampignbtn().click();

            ExcelUtilityCreate eUtil = new ExcelUtilityCreate();

            String cname = eUtil.toGetDataFromExcel("Module2", 0, 1);

            cp.getCname().sendKeys(cname);
            
            String Tsize = eUtil.toGetDataFromExcel("Module2", 0,3);

            cp.getTsize().sendKeys(Tsize);
            
            

            // Click Save
           cp.getCreatecampignbtn().click();

            Reporter.log("Campaign Created Successfully", true);
            
        }

       
		

		

	

	private static WebElement getCreatecampignbtn() {
		// TODO Auto-generated method stub
		return null;
	}
}






