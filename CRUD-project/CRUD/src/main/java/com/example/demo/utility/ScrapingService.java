package com.example.demo.utility;


import org.openqa.selenium.WebElement;

import java.util.List;

import javax.annotation.PostConstruct;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.MovieModel;
import com.example.demo.repository.MovieRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ScrapingService {

	private MovieRepository movieRepository;
	
	private static final String URL = "https://www.imdb.com/chart/top/?ref_=nv_mv_250";
	
	private final ChromeDriver driver ;
	
	@PostConstruct
	void postConstruct() {
		scrape();
	}
	
	
	
	public void scrape() {
		
		driver.get(URL);
		
		
		
		final WebElement movie = driver.findElement(By.xpath("//*[@id='__next']/main/div/div[3]/section/div/div[2]/div"));

		// Required fields
		final List<WebElement> movieTitleList = movie.findElements(By.tagName("H3"));
		final List<WebElement> movieYearList = movie.findElements(By.cssSelector("span.sc-14dd939d-6.kHVqMR.cli-title-metadata-item:nth-child(1)"));
		final List<WebElement> movieRatingList = movie.findElements(By.cssSelector("div.ipc-metadata-list-summary-item__c > div > div > span > div > span"));

		// Extra demands
		final List<WebElement> movieDuration = movie.findElements(By.cssSelector("span.sc-14dd939d-6.kHVqMR.cli-title-metadata-item:nth-child(2)"));
		final List<WebElement> movieGuidanceRating = movie.findElements(By.cssSelector("span.sc-14dd939d-6.kHVqMR.cli-title-metadata-item:nth-child(3)"));

		for(int i = 0; i < 100; i++) {
			
			MovieModel movieModel = new MovieModel();

			movieModel.setId(movieTitleList.get(i).getText().split("\\. ")[0]);
			movieModel.setTitle(movieTitleList.get(i).getText().split("\\. ")[1]);
			movieModel.setYear(movieYearList.get(i).getText());
			movieModel.setStarRating(movieRatingList.get(i).getText());

			movieModel.setDuration(movieDuration.get(i).getText());
			movieModel.setGuidanceRating(movieGuidanceRating.get(i).getText());

			movieRepository.save(movieModel);

		}
		
		driver.quit();
	
	}
}
