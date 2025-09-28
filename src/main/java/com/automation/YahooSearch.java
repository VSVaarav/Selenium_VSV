package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class YahooSearch {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\IdeaProjects\\Java_Automation\\src\\test\\resources\\webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://duckduckgo.com/");
        WebElement searchTextBox = driver.findElement(By.xpath("//input[@name= 'q']"));
        searchTextBox.sendKeys("Selenium Automation");

        WebElement submitBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        submitBtn.click();

        WebElement seleniumLink = driver.findElement(By.xpath("//span[text()='selenium']"));
        seleniumLink.click();

        System.out.println("url of the page ->" +driver.getCurrentUrl());
        Thread.sleep(3000);
        driver.close();

    }
}
