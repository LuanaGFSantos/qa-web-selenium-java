package br.com.luana.qa.pages;

import br.com.luana.qa.core.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InventoryPage extends BasePage {
    private final By inventoryContainer = By.id("inventory_container");
    private final By logo = By.cssSelector(".app_logo");
    private final By addToCartBtn = By.cssSelector("button[data-test^='add-to-cart']");
    private final By cartIcon = By.className("shopping_cart_link");

    @Step("Verificar se a tela de inventário carregou")
    public boolean isLoaded() {
        return isPresent(inventoryContainer) && isPresent(logo);
    }

    @Step("Adicionar primeiro item ao carrinho")
    public void addFirstItemToCart() {
        click(addToCartBtn);
    }

    @Step("Abrir o carrinho de compras")
    public CartPage openCart() {
        click(cartIcon);
        return new CartPage();
    }
}