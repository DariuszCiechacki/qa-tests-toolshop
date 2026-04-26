package io.github.qa.toolshop.test;

import io.github.qa.toolshop.page.home.HomePage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.SeverityLevel.CRITICAL;

@Epic("UI")
@Feature("Home Page")
@DisplayName("Home page checks")
class OpenHomepageTest extends BaseTest {

    @Test
    @Story("User can open home page")
    @Severity(CRITICAL)
    @DisplayName("Open home page loads successfully")
    public void openHomePage() {
        navigateToHomePage();
        Assertions.assertTrue(page().title().toLowerCase().contains("toolshop"));
    }

    @Step("Open home page step")
    public HomePage navigateToHomePage() {
        page().navigate("https://practicesoftwaretesting.com/");
        return new HomePage();
    }
}
