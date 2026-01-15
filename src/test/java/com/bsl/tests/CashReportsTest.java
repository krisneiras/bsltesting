package com.bsl.tests;

import com.codeborne.selenide.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;



public class CashReportsTest extends BaseClassTest {

    @BeforeEach
    void enterSessionReport () {

        sideMenuPage.navigateToModule("menu-item_3","Session Report");

        webdriver().shouldHave(urlContaining(dotenv.get("SESSION_URL")));

        $("#item-sales-daterange-input-1").setValue(dotenv.get("TEST_DATE"));
        $(".applyBtn.btn.btn-sm.btn-primary").click();
        $(".form-control.btn.btn-primary").click();

        $("h2").shouldHave(text("cash report selection"));
    }

    @Test
    void confirmTillSettlement() {
        $$("span.bi.bi-x-circle.icon-red").get(0).click();

        boolean success = false;

        // Recolectamos inputs una sola vez (o podrías recargar en cada ciclo si cambian)
        ElementsCollection allInputs = $$("input.JSFInputNumber").filter(Condition.visible);
        allInputs.shouldBe(CollectionCondition.sizeGreaterThan(0));

        for (int i = 0; i < allInputs.size() && !success; i++) {
            System.out.println("👉 Intentando con input #" + (i + 1));

            SelenideElement inputDeclaBooked = allInputs.get(i);

            // --- Interactuar con el input ---
            inputDeclaBooked.shouldBe(Condition.visible, Condition.enabled);
            inputDeclaBooked.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            inputDeclaBooked.sendKeys("20");
            inputDeclaBooked.pressTab();

            // --- Confirmar ---
            $("#processButton").click();

            // --- Modal ---
            $("[id*='confirmModal']").shouldBe(Condition.visible);
            $("[value='Confirm']").shouldBe(Condition.visible, Condition.enabled).click();

            // --- Mensaje ---
            SelenideElement confirmationMessage = $("label#txPopUpMessage").shouldBe(Condition.visible);
            String msg = confirmationMessage.getText().trim();
            System.out.println("Mensaje recibido: " + msg);

            if (msg.contains("Till Settlement confirmed")) {
                System.out.println("✅ Proceso confirmado con éxito");

                $("#PopUpModal")
                        .shouldBe(Condition.visible)
                        .shouldHave(Condition.text("Till Settlement confirmed"));

                $("button[type='buttonPopUpMessage']")
                        .shouldBe(Condition.visible, Condition.enabled)
                        .click();

                // 🔄 Esperar a que el modal y el blur desaparezcan
                $("#PopUpModal").should(Condition.disappear);
                $$(".modal-backdrop").shouldBe(CollectionCondition.size(0));

                success = true;
            } else {
                System.out.println("❌ Error con input #" + (i + 1) + ", probando el siguiente...");

                // cerrar modal de error antes de seguir
                $("button[type='buttonPopUpMessage']")
                        .shouldBe(Condition.visible, Condition.enabled)
                        .click();

                $("#PopUpModal").should(Condition.disappear);
                $$(".modal-backdrop").shouldBe(CollectionCondition.size(0));
            }
        }

        if (!success) {
            throw new AssertionError("No se logró confirmar el Till Settlement con ninguno de los inputs visibles.");
        }
    }




    @Test
    void correctTillSettlement() {

        //Entramos a las pestaña de confirmados
        $("#pills-historical-tab").click();

        $$("span.bi.bi-x-circle.icon-red").get(1).click();

        // Busca todos los inputs con el atributo 'class'
        ElementsCollection allInputs = $$("input.JSFInputNumber").filter(Condition.visible);

        // Selecciona el segundo input de la colección (índice 1)
        SelenideElement inputDeclaBooked = allInputs.get(0);

        // Luego, usa el código que ya te funcionó para interactuar
        Selenide.executeJavaScript("arguments[0].focus();", inputDeclaBooked);
        Selenide.executeJavaScript("arguments[0].click();", inputDeclaBooked);
        inputDeclaBooked.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        inputDeclaBooked.sendKeys("20");
        inputDeclaBooked.pressTab();

        //Confirmamos la declaracion
        // Find all elements with the ID 'processButton' and select the first one (index 0)
        $("#processButton").click();

            //Manejo de ventana emergente
            // Esperar que el modal aparezca
            $("[id*='confirmModal']").shouldBe(Condition.visible);

            //Ingresamos codigo de operador
            $("#frmCashDetails\\:j_idt97\\:0\\:j_idt101").setValue("1");

            // Click en el botón Confirm usando su atributo, aunque parezca un modal en bootstrap sigue siendo el mismo DOM
            $("[value='Confirm']")
                    .shouldBe(Condition.visible, Condition.enabled)
                    .click();

    }

    @Test
    void printSessionReports() {

    }

}
