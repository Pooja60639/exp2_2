package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

class WebPageTest {

    private static WebDriver driver;

    @BeforeTest
    public void openBrowser() throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        Thread.sleep(2000);

        driver.get("https://pooja60639.github.io/exp2_2/");
    }

    @Test
    public void titleValidationTest() {

        String actualTitle = driver.getTitle();
        String expectedTitle = "My Simple Website";

        Assert.assertEquals(actualTitle, expectedTitle);

        assertTrue(actualTitle.contains("My"),
                "Title should contain 'My'");
    }

    @AfterTest
    public void closeBrowser() throws InterruptedException {

        Thread.sleep(1000);

        driver.quit();
    }
}
