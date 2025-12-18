package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.BaseTest;

public class DashboradTest extends BaseTest {
	
	public void dashboardtest(){
		
	List<WebElement> dash=	driver.findElements(By.className("oxd-main-menu-item--nam"));
   System.out.println(dash.size());
		
		
	}

}
