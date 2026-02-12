package pages;


//package pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class LogoutPage {
//
//  WebDriver driver;
//  Actions actions;
//  WebDriverWait wait;
//
//  // Locators
//  By invoiceLink = By.xpath("//a[contains(normalize-space(),'invoice page')]");
//  By continueBtn = By.xpath("//a[contains(@title,'Continue')]");
//  By accountMenu = By.xpath("//span[normalize-space()='Account']");
//  By logoutOption = By.xpath("//span[normalize-space()='Logout']");
//
//  public LogoutPage(WebDriver driver) {
//      this.driver = driver;
//      this.actions = new Actions(driver);
//      this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//  }
//
//  public void viewInvoiceAndLogout() {
//
//      // Invoice page
//      wait.until(ExpectedConditions.elementToBeClickable(invoiceLink)).click();
//
//      // Continue
//      WebElement continueButton =
//              wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
//      actions.moveToElement(continueButton).perform();
//      continueButton.click();
//
//      // Hover Account
//      WebElement account =
//              wait.until(ExpectedConditions.visibilityOfElementLocated(accountMenu));
//      actions.moveToElement(account).perform();
//
//      // Wait for Logout to become visible & clickable
//      WebElement logout =
//              wait.until(ExpectedConditions.elementToBeClickable(logoutOption));
//
//      logout.click();
//  }
//}




import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//✅ log4j2 imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogoutPage {

  WebDriver driver;
  Actions actions;
  WebDriverWait wait;

  // ✅ Logger
  private static final Logger logger = LogManager.getLogger(LogoutPage.class);

  By logoutOption = By.xpath("//a[@id='logout2']");

  public LogoutPage(WebDriver driver) {
      this.driver = driver;
      this.actions = new Actions(driver);
      this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
      logger.info("LogoutPage initialized");
  }

  public void logout() {


      logger.info("Clicking Logout option");
      WebElement logout =
              wait.until(ExpectedConditions.elementToBeClickable(logoutOption));
      logout.click();

      logger.info("User successfully logged out");
  }
}

