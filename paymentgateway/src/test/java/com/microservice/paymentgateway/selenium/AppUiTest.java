package com.microservice.paymentgateway.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.*;


//@LocalServerPort injects the random HTTP port number that Spring Boot assigns to your application during an integration test.
//How It Works
//• Pairs with RANDOM_PORT. When you annotate a test class with @SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT),
//Spring Boot spins up your embedded server (like Tomcat) on a free, random port instead of the default 8080.
//• Prevents port conflicts. Using a random port ensures your tests don't crash with a Port already in use
//error if your main application—or another test—is already running on 8080.
//• Builds dynamic URLs. Because the port changes on every test run, @LocalServerPort captures that
//active port number into the port variable so Selenium knows which URL to visit ("http://localhost:" + port).
//
//Under the Hood
//@LocalServerPort is a shortcut annotation provided by Spring Boot (org.springframework.boot.test.web.server.LocalServerPort)
//that resolves to @Value("${local.server.port}").



@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AppUiTest {
    @LocalServerPort
    private int port;

    @Autowired
    private WebDriver driver;

    @Test
    void verifyHomePageTitle() {
        driver.get("http://localhost:" + port + "/");
        //assertEquals("Expected Title", driver.getTitle());
        String actualTitle = driver.getTitle();
        assertAll("Verify page title",
                // Pass scenario: confirms the actual title matches what you expect
                () -> assertEquals("Payment_Gateway",actualTitle, "Title should match expected"),

                // Fail/Negative scenario: confirms the actual title is NOT an invalid or error title
                () -> assertNotEquals("404 Not Found",actualTitle, "Title should not be an error page")
        );
    }
}
