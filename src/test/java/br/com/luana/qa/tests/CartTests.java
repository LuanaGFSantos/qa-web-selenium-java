package br.com.luana.qa.tests;

import br.com.luana.qa.pages.CartPage;
import br.com.luana.qa.pages.InventoryPage;
import br.com.luana.qa.pages.LoginPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

@Epic("E-commerce")
@Feature("Carrinho de Compras")
@Tag("web")
public class CartTests extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Adicionar item ao carrinho deve refletir no carrinho")
    void adicionarItemAoCarrinho_deveAparecerNoCarrinho() {
        InventoryPage inv = new LoginPage()
                .open(baseUrl)
                .loginValid("standard_user", "secret_sauce");
        inv.addFirstItemToCart();
        CartPage cart = inv.openCart();
        Assertions.assertEquals(1, cart.getItemCount(), "Carrinho deveria conter 1 item.");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Carrinho vazio deve exibir zero itens")
    void carrinhoVazio_deveExibirZeroItens() {
        InventoryPage inv = new LoginPage()
                .open(baseUrl)
                .loginValid("standard_user", "secret_sauce");
        CartPage cart = inv.openCart();
        Assertions.assertTrue(cart.isEmpty(), "Carrinho deveria estar vazio.");
    }
}
