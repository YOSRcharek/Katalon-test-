import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// --- Test Case: U1_SC2 - Verify rendering on Chrome ---

// 1. Open Chrome
WebUI.openBrowser('')
WebUI.maximizeWindow()

// 2. Navigate to the target URL
String url = "https://www.esprit.tn"   // 👉 remplace par ton URL
WebUI.navigateToUrl(url)

// 3. Vérifier que la page est bien chargée (par exemple via le titre ou un élément du layout)
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Accueil  Esprit/img'), 10) 
// 👉 remplace 'Page_Home/header_logo' par un objet réel de ton Repository

// 4. Vérifier que le layout est bien rendu (pas d’élément cassé, ex: bouton principal visible)
WebUI.verifyElementVisible(findTestObject('Page_Home/main_button')) 
// 👉 adapte selon ton UI

// 5. Fermer le navigateur
WebUI.closeBrowser()
