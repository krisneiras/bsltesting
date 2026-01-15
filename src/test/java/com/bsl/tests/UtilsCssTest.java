package com.bsl.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class UtilsCssTest extends BaseClassTest{

    @BeforeEach
    void enterUtilsCss() {

        sideMenuPage.navigateToModule("menu-item_7","Utils CSS");

    }
    @Test
    void checkStores() {

        enterUtilsCss();
        $("select[name='select-server-form:j_idt50']").click();
        $("option[value='CHAPP093P']").click();
        $("#select-server-form\\:cmdSelectFromServerCommand").click();
        $("#execute-stores-tab").click();
        $("#table-container").isDisplayed();

    }

    @Test
    void deployUtil() {

        enterUtilsCss();
        $("select[name='select-server-form:j_idt50']").click();
        $("option[value='CHAPP093P']").click();
        $("#select-server-form\\:cmdSelectFromServerCommand").click();
        $("#execute-stores-tab").click();
        //----- Select Action -----
        $("#select-store-form\\:select-store-form-execute\\:store-from-table\\:0\\:changeFrom").click();
        $("#filterDropDown").click();
        $(By.linkText("Reserve and Collect")).click();
        $(".form-check-input").click();
        $("#select-store-form\\:select-store-form-execute\\:cmdExecute").click();

        //----- Verify results table displays -----
        $("#employees-table").isDisplayed();

    }

}
