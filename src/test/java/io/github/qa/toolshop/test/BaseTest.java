package io.github.qa.toolshop.test;

import io.github.qa.junit.PlaywrightExtension;
import io.github.qa.toolshop.PlaywrightContext;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({PlaywrightExtension.class, AllureJunit5.class})
public abstract class BaseTest extends PlaywrightContext {
}
