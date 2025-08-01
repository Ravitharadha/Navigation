package navigation.navigation;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.*;

public class NavigationTest {

    WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com");
    }

    @Test
    public void testNavigationToElementsAndForms() {
        WebElement elementsCard = driver.findElement(By.xpath("//h5[text()='Elements']/ancestor::div[contains(@class,'card')]"));
        elementsCard.click();
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("/elements"));
        assertTrue(driver.getTitle().toLowerCase().contains("toolsqa"));

        driver.navigate().back();
        assertEquals("https://demoqa.com/", driver.getCurrentUrl());
        WebElement formsCard = driver.findElement(By.xpath("//h5[text()='Forms']/ancestor::div[contains(@class,'card')]"));
        formsCard.click();
        assertTrue(driver.getCurrentUrl().contains("/forms"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
