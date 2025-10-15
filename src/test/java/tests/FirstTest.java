package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTest extends BaseTest{
	
	@Test
	public void verifyTitle() {
		page.navigate("https://www.google.com/ncr");
		if(page.isVisible("button:has-text('Accept all')")) {
			page.click("button:has-text('Accept all')");
	}
	//System.out.println("Google NCR Opened successfully");
	System.out.println("Page Title:"+ page.title()); // title of the page  is printed here
	}

	/*
	 * public static void main(String[] args) { try(Playwright playwright =
	 * Playwright.create()){ Browser browser = playwright.chromium().launch(new
	 * LaunchOptions()); Page page =browser.newPage();
	 * page.navigate("https://www.google.com"); System.out.println(page.title());
	 * browser.close();
	 * 
	 * } }
	 */

}
