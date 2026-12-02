
package org.example;

import java.util.Set;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Alert;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class HandleCookies {

    public static void main(String[] args) {

        WebDriverManager.edgedriver().setup();

        WebDriver driver = new EdgeDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            driver.manage().window().maximize();

            // Open real cookie consent testing website
            driver.get("https://practice.expandtesting.com/cookie-alert");

            System.out.println("Website opened successfully!");

            // Display cookies before handling
            Set<org.openqa.selenium.Cookie> cookies =
                    driver.manage().getCookies();

            System.out.println("Cookies before handling:");

            for (org.openqa.selenium.Cookie cookie : cookies) {
                System.out.println(
                        cookie.getName() + " = " + cookie.getValue()
                );
            }

            // Handle JavaScript alert if present
            try {
                Alert alert = driver.switchTo().alert();
                alert.accept();
                System.out.println("Alert accepted!");
            } catch (NoAlertPresentException e) {
                System.out.println("No JavaScript alert found.");
            }

            // Find and click cookie consent button
            List<WebElement> buttons = driver.findElements(
                    By.xpath(
                            "//button[contains(translate(normalize-space(.),"
                                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                                    + "'abcdefghijklmnopqrstuvwxyz'),'accept')]"
                    )
            );

            if (!buttons.isEmpty() && buttons.get(0).isDisplayed()) {

                wait.until(ExpectedConditions.elementToBeClickable(
                        buttons.get(0)
                ));

                buttons.get(0).click();

                System.out.println("Cookie consent handled!");

            } else {

                System.out.println(
                        "Accept button not found. Inspect the popup for its locator."
                );
            }

            // Display cookies after handling
            System.out.println("Cookies after handling:");

            for (org.openqa.selenium.Cookie cookie :
                    driver.manage().getCookies()) {

                System.out.println(
                        cookie.getName() + " = " + cookie.getValue()
                );
            }

            System.out.println("Cookie handling test completed!");

            Thread.sleep(3000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}
