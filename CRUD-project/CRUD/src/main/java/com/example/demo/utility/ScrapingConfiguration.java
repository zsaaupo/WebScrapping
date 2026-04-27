package com.example.demo.utility;

import javax.annotation.PostConstruct;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ScrapingConfiguration {
	
	@PostConstruct
	void postConstruct() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\zakaria.sarker\\Documents\\selenium_driver\\chromedriver.exe");
	}
	
	@Bean
	public ChromeDriver driver() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		
		return new ChromeDriver(options);
	}
}
