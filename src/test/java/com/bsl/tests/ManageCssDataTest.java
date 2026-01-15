package com.bsl.tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ManageCssDataTest extends BaseClassTest {

    @Test
    void originServerDown() {
        enterManageData();
        $("#store-code-input").click();
        $$("a.dropdown-item").findBy(text("SRV215P")).click();
        $("#ServerFrom\\:cmdSelectFromServer").click();
        $(".error-msg").shouldHave(text("An error has ocurred when connecting to the server or not stores in this server"));

    }

    @Test
    void destinationServerDown() {
        enterManageData();
        $("#store-code-input").click();
        $$("a.dropdown-item").findBy(text("CHAPP083Q")).click();
        $("#ServerFrom\\:cmdSelectFromServer").click();
        $("input#ServerFrom\\:j_idt59\\:0\\:changeFrom").click();
        $("#store-code-input-to").click();
        $$("a.dropdown-item").findBy(text("SRV215P")).click();
        $("#ServerFrom\\:cmdSelectToServer").click();
        $("#server-error-to").shouldHave(text("An error has ocurred when connecting to the server or not stores in this server"));

    }

    @Test
    void successfulDataTransfer() {

        enterManageData();
        $("#store-code-input").click();
        $$("a.dropdown-item").findBy(text("CHAPP083Q")).click();
        $("#ServerFrom\\:cmdSelectFromServer").click();
        $("input#ServerFrom\\:j_idt59\\:0\\:changeFrom").click();
        $("#store-code-input-to").click();
        $$("a.dropdown-item").findBy(text("CHAPP083Q")).click();
        $("#ServerFrom\\:cmdSelectToServer").click();
        $("#ServerFrom\\:j_idt72\\:1\\:changeTo").click();
        $("#ServerFrom\\:param_1").click();
        $("#ServerFrom\\:Btn_execute").click();
        $(".bi.bi-check-circle.icon-green").shouldBe(visible);


    }

    void enterManageData(){

        sideMenuPage.navigateToModule("menu-item_7","Manage CSS Data");


    }
}
