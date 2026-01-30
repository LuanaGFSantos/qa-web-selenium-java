package br.com.luana.qa.tests;

import br.com.luana.qa.pages.InventoryPage;
import br.com.luana.qa.pages.LoginPage;
import br.com.luana.qa.listeners.ScreenshotOnFailureExtension;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({ScreenshotOnFailureExtension.class})
@Epic("E-commerce")
@Feature("Login")
@Tag("web")
public class LoginTests extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Usuário consegue se autenticar com sucesso")
    @DisplayName("Login válido deve abrir o inventário")
    void loginValido_deveAbrirInventario() {
        InventoryPage inv = new LoginPage()
                .open(baseUrl)
                .loginValid("standard_user", "secret_sauce");

        Assertions.assertTrue(inv.isLoaded(), "Inventário não carregou após login válido.");
    }

    @Nested
    @DisplayName("Login inválido")
    class LoginInvalido {

        @Test
        @Severity(SeverityLevel.NORMAL)
        @Story("Usuário recebe feedback ao errar credenciais")
        @DisplayName("Senha incorreta deve exibir mensagem de erro")
        void senhaIncorreta_deveExibirErro() {
            String error = new LoginPage()
                    .open(baseUrl)
                    .loginInvalid("standard_user", "senha_errada")
                    .getErrorMessage();

            Assertions.assertTrue(error.toLowerCase().contains("error")
                    || error.toLowerCase().contains("epic sadface"),
                    "Mensagem de erro não exibida: " + error);
        }

        @Test
        @Severity(SeverityLevel.MINOR)
        @DisplayName("Usuário vazio deve exibir erro")
        void usuarioVazio_deveExibirErro() {
            String error = new LoginPage()
                    .open(baseUrl)
                    .loginInvalid("", "secret_sauce")
                    .getErrorMessage();

            Assertions.assertFalse(error.isBlank(), "Mensagem de erro deveria aparecer.");
        }

        @Test
        @Severity(SeverityLevel.NORMAL)
        @DisplayName("Login com ambos os campos em branco deve exibir erro")
        void ambosCamposEmBranco_deveExibirErro() {
            String error = new LoginPage()
                    .open(baseUrl)
                    .loginInvalid("", "")
                    .getErrorMessage();
            Assertions.assertFalse(error.isBlank(), "Mensagem de erro deveria aparecer.");
        }

        @Test
        @Severity(SeverityLevel.NORMAL)
        @DisplayName("Login com usuário bloqueado deve exibir erro de bloqueio")
        void usuarioBloqueado_deveExibirErro() {
            String error = new LoginPage()
                    .open(baseUrl)
                    .loginInvalid("locked_out_user", "secret_sauce")
                    .getErrorMessage();
            Assertions.assertTrue(error.toLowerCase().contains("locked") || error.toLowerCase().contains("bloqueado"),
                    "Mensagem de bloqueio não exibida: " + error);
        }

        @Test
        @Severity(SeverityLevel.NORMAL)
        @DisplayName("Inventário deve exibir elementos principais após login válido")
        void inventario_deveExibirElementosPrincipais() {
            InventoryPage inv = new LoginPage()
                    .open(baseUrl)
                    .loginValid("standard_user", "secret_sauce");
            Assertions.assertTrue(inv.isLoaded(), "Inventário não carregou corretamente.");
            // Aqui você pode adicionar mais asserts para outros elementos se InventoryPage for expandida
        }
    }
}