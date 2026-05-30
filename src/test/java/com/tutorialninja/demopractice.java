package com.tutorialninja;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class demopractice {

    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
//        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("apple iphone 16");
//        List<WebElement> iphone=driver.findElements(By.xpath("//input[@type='text']/following::ul[1]/li"));
//
//
//
//        for(WebElement we:iphone){
//            System.out.println(we.getText());
//        }
        try {
            WebElement fashion = driver.findElement(
                    By.xpath("//div[@class='zj_MPn k917Wb']/child::div[@class='tVzyDb']//span[text()='Fashion']")
            );

            Actions ac = new Actions(driver);
            ac.moveToElement(fashion).perform();

            WebElement mensBottomWear = driver.findElement(By.partialLinkText("Men's Bottom Wear"));
            ac.moveToElement(mensBottomWear).perform();

            WebElement mensTrousers = driver.findElement(By.partialLinkText("Men's Trousers"));
            mensTrousers.click();

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            driver.quit();
        }




    }
}
