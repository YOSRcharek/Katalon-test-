import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Open browser and navigate
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.esprit.tn/')

// Measure response time for first menu click
long startTime1 = System.currentTimeMillis()
WebUI.click(findTestObject('Object Repository/Page_Accueil  Esprit/a'))
long endTime1 = System.currentTimeMillis()
println("Response time for first menu: " + (endTime1 - startTime1) + " ms")

// Measure response time for second menu click
long startTime2 = System.currentTimeMillis()
WebUI.click(findTestObject('Object Repository/Page_Accueil  Esprit/a_1'))
long endTime2 = System.currentTimeMillis()
println("Response time for second menu: " + (endTime2 - startTime2) + " ms")

// Close browser
WebUI.closeBrowser()
