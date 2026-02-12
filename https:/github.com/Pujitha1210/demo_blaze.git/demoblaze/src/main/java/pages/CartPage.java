package pages;


	//package pages;
	//
	//import org.openqa.selenium.*;
	//import org.openqa.selenium.interactions.Actions;
	//
	//public class CartPage {
	//
//	    WebDriver driver;
//	    Actions actions;
	//
//	    public CartPage(WebDriver driver) {
//	        this.driver = driver;
//	        this.actions = new Actions(driver);
//	    }
	//
//	    By product = By.xpath("//a[contains(@data-id,'120')]");
//	    By descriptionTab = By.xpath("//a[contains(normalize-space(),'Description')]");
//	    By addToCartBtn = By.xpath("//a[contains(@class,'cart')]");
	//
//	    public void addProductToCart() throws InterruptedException {
//	        driver.findElement(product).click();
//	        Thread.sleep(1000);
	//
//	        actions.moveToElement(driver.findElement(descriptionTab)).perform();
//	        driver.findElement(addToCartBtn).click();
	//
//	        Thread.sleep(2000);
//	    }
	//}



	

	import org.openqa.selenium.*;
	import org.openqa.selenium.interactions.Actions;

	// ✅ log4j2 imports
	import org.apache.logging.log4j.LogManager;
	import org.apache.logging.log4j.Logger;

	public class CartPage {

	    WebDriver driver;
	    Actions actions;

	    // ✅ Logger instance
	    private static final Logger logger = LogManager.getLogger(CartPage.class);

	    public CartPage(WebDriver driver) {
	        this.driver = driver;
	        this.actions = new Actions(driver);
	        logger.info("CartPage initialized");
	    }

	    By product = By.xpath("//a[contains(@data-id,'120')]");
	    By descriptionTab = By.xpath("//a[contains(normalize-space(),'Description')]");
	    By addToCart = By.xpath("//a[contains(@class,'btn-success')]");
	    By cartLink = By.xpath("//a[@id='cartur']");

	    public void addProductToCart() throws InterruptedException {
	    	WebElement cartBtn = driver.findElement(addToCart);
	        actions.moveToElement(cartBtn)
	               .perform();
	        cartBtn.click();
	        Thread.sleep(2000);
	        
	        Alert alert = driver.switchTo().alert();
	        alert.accept();
	        Thread.sleep(1000);
	        driver.findElement(cartLink).click();
	        Thread.sleep(2000);
	    }
	}



