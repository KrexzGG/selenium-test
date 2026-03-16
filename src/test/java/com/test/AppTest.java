package com.test;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AppTest {

@Test
public void testGoogle() {

WebDriver driver = new ChromeDriver();

driver.get("https://www.google.com");

System.out.println("Title: " + driver.getTitle());

driver.quit();

}

}