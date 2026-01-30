package br.com.luana.qa.pages;

import br.com.luana.qa.core.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage extends BasePage {
    private final By cartList = By.className("cart_list");
    private final By cartItem = By.className("cart_item");
    private final By checkoutBtn = By.id("checkout");
    private final By continueShoppingBtn = By.id("continue-shopping");

    @Step("Verificar se o carrinho está vazio")
    public boolean isEmpty() {
        return driver.findElements(cartItem).isEmpty();
    }

    @Step("Obter quantidade de itens no carrinho")
    public int getItemCount() {
        return driver.findElements(cartItem).size();
    }

    @Step("Clicar em Checkout")
    public void clickCheckout() {
        click(checkoutBtn);
    }

    @Step("Clicar em Continuar Comprando")
    public void clickContinueShopping() {
        click(continueShoppingBtn);
    }
}
