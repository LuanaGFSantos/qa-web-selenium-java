📌 QA Web Selenium Java — JUnit 5 + Page Object + Allure + Chrome & Edge
Projeto de automação de testes Web utilizando:

Selenium WebDriver 4
JUnit 5
Page Object Pattern
WebDriverManager (Chrome e Edge automáticos)
Allure Reports
Paralelismo (JUnit Platform)
CI com GitHub Actions

Este repositório demonstra uma arquitetura limpa, escalável e profissional,
ideal para portfólio SDET/QA Automation.

🚀 Tecnologias Utilizadas

































TecnologiaVersãoJava17Selenium4.xJUnit5.xWebDriverManager5.xAllure2.xMaven3.x

📁 Estrutura do Projeto
qa-web-selenium-java/
├── pom.xml
├── README.md
├── .github/workflows/ci.yml
│
├── src
│   ├── main
│   │   └── java/br/com/luana/qa/core
│   │         ├── BasePage.java
│   │         ├── DriverFactory.java
│   │         └── ConfigManager.java
│   │
│   └── test
│       ├── java/br/com/luana/qa
│       │   ├── listeners
│       │   │     └── ScreenshotOnFailureExtension.java
│       │   ├── pages
│       │   │     ├── LoginPage.java
│       │   │     └── InventoryPage.java
│       │   └── tests
│       │         ├── BaseTest.java
│       │         └── LoginTests.java
│       │
│       └── resources
│             ├── config.properties
│             └── junit-platform.properties


🧠 Arquitetura e Boas Práticas Aplicadas
✔ Page Object Pattern
✔ Driver thread-safe via ThreadLocal
✔ Separação clara entre Page, Test, Core e Config
✔ Allure com screenshots automáticos em falha
✔ Paralelismo configurado com junit-platform.properties
✔ Testes independentes e reutilizáveis
✔ Suporte a múltiplos browsers (Chrome e Edge)
✔ CI/CD com GitHub Actions

▶️ Como Executar os Testes
Via Maven (local)
Shellmvn clean testMostrar mais linhas
Rodar com browser específico
Shellmvn clean test -Dbrowser=chromeMostrar mais linhas
Shellmvn clean test -Dbrowser=edgeMostrar mais linhas
Rodar com navegador visível
Shellmvn clean test -Dheadless=falseMostrar mais linhas

📊 Gerar Relatório Allure
Após rodar os testes:
Shellmvn allure:serveMostrar mais linhas
Isso abre o relatório localmente.

☁️ CI — GitHub Actions
O workflow em .github/workflows/ci.yml executa:

Testes no Chrome e Edge
Modo headless
Upload de artefatos Allure


👩🏻‍💻 Autor
Luana Ferreira Santos
QA Automation | SDET
Projeto desenvolvido para estudos, portfólio e evolução profissional.