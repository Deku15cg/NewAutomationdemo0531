package com.tutorialninja;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WindowhandleDemo {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","./src/test/resources/chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.irctc.co.in/nget/train-search");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//        To enable the driver to wait for particular time before quiting we need to implement the explicit wait in the Code

        try{
            driver.findElement(By.xpath("//button[@type='submit' and text()='OK']")).click();
           driver.findElement(By.partialLinkText("HOTELS")).click();
//           wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div[class='HomeMainText'] h1")));
           driver.findElement(By.xpath("//i[@class='IRFlight']")).click();
           wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".FullSrchBox.slider-text")));

        }catch (Exception e){
            System.out.println(e.getMessage());

        }
        finally {
            driver.quit();
        }

    }

}
