package com.automation;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
public class guru99 {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\IdeaProjects\\Java_Automation\\src\\test\\resources\\webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        // Launch application
        driver.get("https://www.guru99.com/");

        //Resize current window (Maximize)
        driver.manage().window().maximize();


        Thread.sleep(10000);

        //Close the browser
        driver.quit();
    }
}




