import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.esprit.tn/')

WebUI.waitForPageLoad(30)

WebDriver driver = DriverFactory.getWebDriver()

boolean sufficientImagesLoaded = false
int timeoutSeconds = 20
int elapsed = 0
int pollingInterval = 500 // ms
double threshold = 0.9 // 90% images loaded

while (elapsed < timeoutSeconds * 1000) {
    List<WebElement> images = driver.findElements(By.tagName('img'))
    int totalImages = images.size()
    int loadedCount = 0

    for (WebElement img : images) {
        Boolean loaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
            "return arguments[0].complete && arguments[0].naturalWidth > 0", img)
        if (loaded) loadedCount++
    }

    double loadedRatio = totalImages == 0 ? 1 : (loadedCount / (double) totalImages)

    WebUI.comment("Images loaded: ${loadedCount} / ${totalImages} (${String.format('%.2f', loadedRatio*100)}%)")

    if (loadedRatio >= threshold) {
        sufficientImagesLoaded = true
        break
    }

    Thread.sleep(pollingInterval)
    elapsed += pollingInterval
}

if (sufficientImagesLoaded) {
    WebUI.comment("✅ Test passed: At least ${threshold*100}% of images loaded within ${timeoutSeconds} seconds.")
} else {
    WebUI.comment("❌ Test failed: Less than ${threshold*100}% of images loaded after ${timeoutSeconds} seconds.")
    assert false : "Not enough images loaded within timeout."
}

WebUI.closeBrowser()
