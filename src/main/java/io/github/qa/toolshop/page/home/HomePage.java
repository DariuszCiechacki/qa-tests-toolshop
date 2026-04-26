package io.github.qa.toolshop.page.home;

import io.github.qa.toolshop.page.ToolshopPage;
import org.junit.jupiter.api.Assertions;

public class HomePage extends ToolshopPage {

    @Override
    protected void ensureIsOnPage() {
        Assertions.assertTrue(
                page().title().toLowerCase().contains("toolshop"),
                "Expected Toolshop home page to be loaded."
        );
    }
}
