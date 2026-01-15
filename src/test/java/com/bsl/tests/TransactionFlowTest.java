package com.bsl.tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;


public class TransactionFlowTest extends BaseClassTest{

    @Test
    void predefinedSearch() {
        enterTransactionFlow();
        // -------- Timeline --------
        $$("#dropdownMenuButton").get(1).click();
        $("input[value='THIS YEAR']").click();

        // -------- View --------
        $$("#dropdownMenuButton").get(2).click();
        $("input[value='VIEW MONTH']").click();

        // -------- Store --------
        $$("#dropdownMenuButton").get(3).click();
        $("input[value='7001005']").click();

        $("#filtersForm\\:BTN-Search").click();

        // Ensure chart is visible after executing search
        $("#transactionChart").isDisplayed();
    }

    @Test
    void customSearch() {
        enterTransactionFlow();
    }

    void enterTransactionFlow() {

        sideMenuPage.navigateToModule("menu-item_427","KPI Transactions");

    }
}
