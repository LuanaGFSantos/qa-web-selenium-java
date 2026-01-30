
package br.com.luana.qa.pages;

import br.com.luana.qa.core.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InventoryPage extends BasePage {
    private final By inventoryContainer = By.id("inventory_container");
    private final By logo = By.cssSelector(".app_logo");

    @Step("Verificar se a tela de inventário carregou")
    public boolean isLoaded() {
        return isPresent(inventoryContainer) && isPresent(logo);
    }
}
