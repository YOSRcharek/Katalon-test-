import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

long startTime = System.currentTimeMillis()

WebUI.navigateToUrl('https://www.esprit.tn/')

WebUI.waitForPageLoad(30)

long endTime = System.currentTimeMillis()

long loadTime = endTime - startTime

WebUI.comment("Page Load Time: ${loadTime} ms")

if (loadTime > 2000) {
    WebUI.comment("❌ FAIL: Page took longer than 2 seconds to load.")
    assert false : "Page load time exceeded 2 seconds."
} else {
    WebUI.comment("✅ PASS: Page loaded within 2 seconds.")
}

WebUI.closeBrowser()
