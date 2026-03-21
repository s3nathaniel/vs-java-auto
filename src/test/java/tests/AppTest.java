package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.WebDriverConditions.*;

public class AppTest {

    @BeforeAll
    static void setUp() {
        Configuration.baseUrl = "https://testingit.ru";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        Configuration.browserCapabilities = options;
    }

    @Test
    void Auth() {
    open("/"); // главная
        sleep(10000);

    // нажимаем на кнопку/ссылку "Войти"
    $("a[href='special.html']")
    .scrollTo()
    .shouldBe(visible)
    .click();   
        sleep(10000);

    // проверяем, что перешли
    webdriver().shouldHave(urlContaining("special.html"));
    }
}
