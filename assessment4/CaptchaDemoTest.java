package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;

public class CaptchaDemoTest {

    @Test
    public void handleCaptcha() {

        WebDriver driver = new ChromeDriver();

        try {

            // Open our local CAPTCHA practice page
            File file = new File("test-pages/captcha-demo.html");
            driver.get(file.toURI().toString());

            driver.manage().window().maximize();

            System.out.println("Website opened successfully.");

            // Read CAPTCHA text
            String captcha = driver.findElement(
                    By.id("captchaText")
            ).getText();

            System.out.println("CAPTCHA detected: " + captcha);

            // Enter CAPTCHA automatically
            WebElement input = driver.findElement(
                    By.id("captchaInput")
            );

            input.sendKeys(captcha);

            System.out.println("CAPTCHA entered successfully.");

            // Submit CAPTCHA
            driver.findElement(
                    By.id("submitBtn")
            ).click();

            // Verify result
            String result = driver.findElement(
                    By.id("result")
            ).getText();

            System.out.println("Result: " + result);

            if (result.equals("CAPTCHA Verified Successfully!")) {
                System.out.println("TEST PASSED");
            } else {
                System.out.println("TEST FAILED");
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            System.out.println("Browser closed.");

        }
    }
}