import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import java.nio.file.Files
import java.nio.file.Paths

String baseUrl = "https://www.esprit.tn/"
int repetitions = 3
int expectedMaxTime = 2000 // ms
String screenshotDir = "Screenshots/AI_Test/"

// Crée le dossier si non existant
Files.createDirectories(Paths.get(screenshotDir))

WebUI.openBrowser('')
WebUI.navigateToUrl(baseUrl)
WebUI.waitForPageLoad(30)

WebDriver driver = DriverFactory.getWebDriver()

// Récupère tous les liens internes du menu principal
List<WebElement> menuLinks = driver.findElements(By.xpath("//nav//a[contains(@href, '${baseUrl}')]"))
Set<String> pageUrls = new LinkedHashSet<>()

menuLinks.each { link ->
    String href = link.getAttribute("href")
    if (href != null && href.startsWith(baseUrl)) {
        pageUrls.add(href)
    }
}

println "Found ${pageUrls.size()} menu/sub-pages to test."

pageUrls.each { url ->
    println "\n=== Testing ${url} ==="
    long totalTime = 0

    for (int i = 1; i <= repetitions; i++) {
        long startTime = System.currentTimeMillis()
        WebUI.navigateToUrl(url)
        WebUI.waitForPageLoad(30)
        long endTime = System.currentTimeMillis()

        long loadTime = endTime - startTime
        totalTime += loadTime
        println "Load #${i}: ${loadTime} ms"

        // Capture d’écran automatique
        String screenshotPath = "${screenshotDir}${url.replaceAll('[^a-zA-Z0-9]', '_')}_run${i}.png"
        WebUI.takeScreenshot(screenshotPath)
        println "Screenshot saved: ${screenshotPath}"
    }

    long averageTime = totalTime / repetitions
    println "Average load time: ${averageTime} ms"

    if (averageTime <= expectedMaxTime) {
        KeywordUtil.markPassed("✅ Page ${url} loaded within expected time.")
    } else {
        KeywordUtil.markFailed("❌ Page ${url} is too slow: ${averageTime} ms")
    }

    // Ici, tu peux comparer les screenshots avec une baseline pour vérifier l'UI
    // Exemple : VisualAI.compare(currentScreenshot, baselineScreenshot)
}

WebUI.closeBrowser()
