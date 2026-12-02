
package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DemoJDBCconnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/qadbt";
        String dbUser = "root";
        String dbPassword = "Naziya@123";

        WebDriver driver = null;

        try {

            // STEP 1: Connect to MySQL
            Connection con = DriverManager.getConnection(
                    url, dbUser, dbPassword
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

            // STEP 2: Display complete database table
            System.out.println("\n========== GIT CREDENTIALS TABLE ==========");

            String tableQuery =
                    "SELECT id, name, username FROM gitcredentials";

            Statement st = con.createStatement();
            ResultSet tableRs = st.executeQuery(tableQuery);

            System.out.printf("%-10s %-15s %-20s%n",
                    "ID", "NAME", "USERNAME");

            System.out.println("---------------------------------------------");

            while (tableRs.next()) {

                System.out.printf("%-10d %-15s %-20s%n",
                        tableRs.getInt("id"),
                        tableRs.getString("name"),
                        tableRs.getString("username"));
            }

            tableRs.close();
            st.close();

            System.out.println("=============================================");

            // STEP 3: Fetch Naziya's latest record
            String query =
                    "SELECT username, password FROM gitcredentials " +
                            "WHERE name = ? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "Naziya");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String username = rs.getString("username");
                String password = rs.getString("password");

                System.out.println("\nNaziya's credentials fetched!");
                System.out.println("Username: " + username);
                System.out.println("Password: ********");

                // STEP 4: Configure Edge browser
                System.out.println("\nOpening Microsoft Edge...");

                WebDriverManager.edgedriver().setup();

                driver = new EdgeDriver();
                driver.manage().window().maximize();

                WebDriverWait wait = new WebDriverWait(
                        driver, Duration.ofSeconds(20)
                );

                // STEP 5: Open GitHub
                driver.get("https://github.com/login");


                System.out.println("GitHub opened successfully!");

                // STEP 6: Enter username
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("login_field")
                        )
                ).sendKeys(username);

                // STEP 7: Enter password
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("password")
                        )
                ).sendKeys(password);

                System.out.println("Login fields filled successfully!");

                // STEP 8: Click Sign in
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.name("commit")
                        )
                ).click();

                System.out.println("Sign in button clicked!");

            } else {

                System.out.println("Naziya record not found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
