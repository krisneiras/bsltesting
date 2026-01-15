package com.bsl.tests;

import com.bsl.pages.AuthPage;
import com.bsl.pages.SideMenuPage;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.BeforeEach;

public class BaseClassTest {

    protected static final Dotenv dotenv = Dotenv.configure().load();
    protected final AuthPage authPage = new AuthPage();
    protected final SideMenuPage sideMenuPage = new SideMenuPage();

    @BeforeEach
    void setupLogin() {
        Configuration.timeout=8000;
        Configuration.holdBrowserOpen = true;
        Selenide.clearBrowserCookies();
        authPage.loginAndServerSelection();
        Selenide.clearBrowserLocalStorage();
    }

}
