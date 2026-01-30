
package br.com.luana.qa.pages;

import br.com.luana.qa.core.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By userField = By.id("user-name");
    private final By passField = By.id("password");
    private final By loginBtn  = By.id("login-button");
    private final By errorMsg  = By.cssSelector("[data-test='error']");

    @Step("Abrir página de login: {baseUrl}")
    public LoginPage open(String baseUrl) {
        driver.get(baseUrl);
        return this;
    }

    @Step("Login válido com usuário: {username}")
    public InventoryPage loginValid(String username, String password) {
        type(userField, username);
        type(passField, password);
        click(loginBtn);
        return new InventoryPage();
    }

    @Step("Login inválido com usuário: {username}")
    public LoginPage loginInvalid(String username, String password) {
        type(userField, username);
        type(passField, password);
        click(loginBtn);
        return this;
    }

    @Step("Ler mensagem de erro")
    public String getErrorMessage() {
        return getText(errorMsg);
    }
}
