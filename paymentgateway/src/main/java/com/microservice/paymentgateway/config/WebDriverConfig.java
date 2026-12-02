package com.microservice.paymentgateway.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebDriverConfig {

//    Automatic Cleanup. Setting destroyMethod = "quit" ensures
//    Spring closes the browser process cleanly when the application context shuts down.
    @Bean(destroyMethod = "quit")
    public WebDriver webDriver() {
        ChromeOptions options = new ChromeOptions();
        // Uncomment the line below when running in CI/CD or headless environments
        // options.addArguments("--headless=new");
        return new ChromeDriver(options);
    }
}
