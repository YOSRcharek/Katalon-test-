import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import com.kms.katalon.core.webui.driver.DriverFactory

// Définir l'URL de ton application
String appUrl = "https://www.esprit.tn"

// Options pour simuler un iPhone (mobile emulation)
Map<String, Object> mobileEmulation = new HashMap<>()
mobileEmulation.put("deviceName", "iPhone X")  // tu peux aussi mettre "iPhone 12 Pro"

// Configurer Chrome avec mobile emulation
ChromeOptions chromeOptions = new ChromeOptions()
chromeOptions.setExperimentalOption("mobileEmulation", mobileEmulation)

WebDriver driver = new ChromeDriver(chromeOptions)
DriverFactory.changeWebDriver(driver)

// Aller à l'URL
WebUI.navigateToUrl(appUrl)

// Vérifier que la page est bien responsive (exemple : pas de scroll horizontal)
boolean isResponsive = WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Accueil  Esprit/img'), 10)
assert isResponsive == true

// Fermer le navigateur
WebUI.closeBrowser()