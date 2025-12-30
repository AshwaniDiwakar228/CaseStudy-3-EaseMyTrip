package com.EaseMyTrip;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.testng.annotations.Test;

	import utility.Helper;

	public class RadioButton {
		public WebDriver driver;
		@Test
		public void Buttons() throws InterruptedException {
		   driver=Helper.startBrowser("Chrome");
		   driver.get("https://www.easemytrip.com/?utm_campaign=788997081&utm_source=g_c&utm_medium=cpc&utm_term=e_easemytrip&adgroupid=39319940377&gad_source=1&gad_campaignid=788997081&gbraid=0AAAAADo_0-gp--4bqU-WKeegn7WdtidFQ&gclid=Cj0KCQiAgbnKBhDgARIsAGCDdlfguo_483f15o9qYx0AdX-iFw4cXqaBUBCNhK1d6u9LL-HVScC0zMcaAm8CEALw_wcB");

		   List<WebElement> liElements = driver.findElements(By.xpath("//nav[@id='divFamilyFare']//ul/li"));
	       System.out.println("Number of li elements: " + liElements.size());
	       for (WebElement li : liElements) {
	           System.out.println("Option: " + li.getText());
	       }
	       driver.quit();

		}
	}
