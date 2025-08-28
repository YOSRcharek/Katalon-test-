import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil

// Threshold in milliseconds
long threshold = 2000

// Open browser
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.esprit.tn/')

// --- First menu click ---
long startTime = System.currentTimeMillis()
WebUI.click(findTestObject('Object Repository/Page_Accueil  Esprit/a'))
long endTime = System.currentTimeMillis()
long responseTime = endTime - startTime
println "Response time for first menu click: ${responseTime} ms"

if (responseTime < threshold) {
    KeywordUtil.markPassed("✅ First menu click is fast: ${responseTime} ms")
} else {
    KeywordUtil.markFailed("❌ First menu click is too slow: ${responseTime} ms")
}

// --- Second menu click ---
startTime = System.currentTimeMillis()
WebUI.click(findTestObject('Object Repository/Page_Accueil  Esprit/a_1'))
endTime = System.currentTimeMillis()
responseTime = endTime - startTime
println "Response time for second menu click: ${responseTime} ms"

if (responseTime < threshold) {
    KeywordUtil.markPassed("✅ Second menu click is fast: ${responseTime} ms")
} else {
    KeywordUtil.markFailed("❌ Second menu click is too slow: ${responseTime} ms")
}

// Close browser
WebUI.closeBrowser()
