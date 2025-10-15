package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {
	private final Page page;
	private final String timeLink ="//span[normalize-space()='Time']";
	
	public HomePage(Page page){
		this.page = page;
	}
	
	public void clickTimeLink(){
		page.click(timeLink);
		
	}
	
}
