import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// List of screen resolutions to test
def resolutions = [
    [1920, 1080],  // Full HD
    [1366, 768],   // Laptop standard
    [1024, 768],   // Tablet landscape
    [768, 1024],   // Tablet portrait
    [375, 812]     // iPhone X
]

// URL of your homepage
String url = "https://www.esprit.tn/"

// Loop through each resolution
for (def res : resolutions) {
    int width = res[0]
    int height = res[1]

    WebUI.openBrowser('')
    WebUI.setViewPortSize(width, height)
    WebUI.navigateToUrl(url)

    // Optional: Add a short wait to visually check layout
    WebUI.delay(2)

    // Here you could add verification steps if needed
    // Example: Check if a specific element is visible
    // WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Home/logo'))

    println "✅ Tested resolution: ${width}x${height}"

    WebUI.closeBrowser()
}
