import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory as CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as MobileBuiltInKeywords
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testcase.TestCaseFactory as TestCaseFactory
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository as ObjectRepository
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WSBuiltInKeywords
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUiBuiltInKeywords
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.SelectorMethod

import com.thoughtworks.selenium.Selenium
import org.openqa.selenium.firefox.FirefoxDriver
import org.openqa.selenium.WebDriver
import com.thoughtworks.selenium.webdriven.WebDriverBackedSelenium
import static org.junit.Assert.*
import java.util.regex.Pattern
import static org.apache.commons.lang3.StringUtils.join
import org.testng.asserts.SoftAssert
import com.kms.katalon.core.testdata.CSVData
import org.openqa.selenium.Keys as Keys

SoftAssert softAssertion = new SoftAssert();
WebUI.openBrowser('https://www.google.com/')
def driver = DriverFactory.getWebDriver()
String baseUrl = "https://www.google.com/"
selenium = new WebDriverBackedSelenium(driver, baseUrl)
selenium.open("https://juice-shop.herokuapp.com/#/search")
selenium.click("xpath=//button[@id='navbarAccount']/span[2]")
assertEquals("Logout", selenium.getText("xpath=//button[@id='navbarLogoutButton']/span"));
selenium.click("xpath=//div[4]/div/div")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='Apple Juice (1000ml)'])[1]/following::span[2]")
selenium.open("https://juice-shop.herokuapp.com/#/basket")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='Account'])[2]/following::span[6]")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='EN'])[1]/following::div[2]")
assertEquals("Your Basket (admin@juice-sh.op)", selenium.getText("xpath=(.//*[normalize-space(text()) and normalize-space(.)='EN'])[1]/following::h1[1]"));
selenium.open("https://juice-shop.herokuapp.com/#/address/select")
assertEquals("Select an address", selenium.getText("xpath=//div[@id='card']/app-address/mat-card/div/h1"));
selenium.open("https://juice-shop.herokuapp.com/#/address/select")
selenium.click("id=mat-radio-45-input")
selenium.open("https://juice-shop.herokuapp.com/#/delivery-method")
selenium.click("id=mat-radio-46-input")
selenium.open("https://juice-shop.herokuapp.com/#/payment/shop")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='EN'])[1]/following::h1[1]")
assertEquals("My Payment Options", selenium.getText("xpath=(.//*[normalize-space(text()) and normalize-space(.)='EN'])[1]/following::h1[1]"));
selenium.click("id=mat-radio-49-input")
selenium.open("https://juice-shop.herokuapp.com/#/order-summary")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='You can review this order before it is finalized.'])[1]/following::span[3]")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='Apple Juice (1000ml)'])[1]/following::div[3]")
selenium.open("https://juice-shop.herokuapp.com/#/order-completion/5267-d054816ef4e25040")
selenium.click("xpath=(.//*[normalize-space(text()) and normalize-space(.)='EN'])[1]/following::div[4]")
assertEquals("Thank you for your purchase!", selenium.getText("xpath=(.//*[normalize-space(text()) and normalize-space(.)='EN'])[1]/following::h1[1]"));
selenium.click("xpath=//button[@id='navbarAccount']/span[2]/span")
selenium.open("https://juice-shop.herokuapp.com/#/")
selenium.click("xpath=//button[@id='navbarLogoutButton']/span")
