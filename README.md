 QA Web Selenium Java — Test Automation

🏷 Badges
!Java
!Selenium
!JUnit5
!Allure
!GitHub Actions

📌 Resumo do Projeto
Este repositório demonstra um framework de automação Web com:

Selenium WebDriver 4
JUnit 5
Page Object Pattern
WebDriverManager (Chrome & Edge automáticos)
Allure Reports (com screenshots em falhas)
Paralelismo com JUnit Platform
CI/CD com GitHub Actions
Arquitetura limpa, modular e escalável

Focado em qualidade, manutenção e boas práticas recomendadas para SDET.

🚀 Tecnologias Utilizadas
Java 17
Selenium 4.x
JUnit 5.x
WebDriverManager 5.x
Allure Reports 2.x
Maven 3.x

📁 Estrutura do Projeto
qa-web-selenium-java/
├── pom.xml
├── README.md
├── .github/
│   └── workflows/
│       └── ci.yml
├── src
│   ├── main
│   │   └── java/br/com/luana/qa/core
│   │       ├── BasePage.java
│   │       ├── DriverFactory.java
│   │       └── ConfigManager.java
│   └── test
│       ├── java/br/com/luana/qa
│       │   ├── listeners/
│       │   │   └── ScreenshotOnFailureExtension.java
│       │   ├── pages/
│       │   │   ├── LoginPage.java
│       │   │   └── InventoryPage.java
│       │   └── tests/
│       │       ├── BaseTest.java
│       │       └── LoginTests.java
│       └── resources
│           ├── config.properties
│           └── junit-platform.properties


🧠 Arquitetura & Boas Práticas
✔ Arquitetura limpa e modular
✔ Page Object Model (POM)
✔ WebDriver thread-safe (ThreadLocal)
✔ Separação clara entre Core, Pages, Tests e Config
✔ Paralelismo configurado com junit-platform.properties
✔ Allure Reports com screenshots automáticos
✔ Testes independentes e reutilizáveis
✔ Suporte a múltiplos browsers (Chrome e Edge)
✔ CI com GitHub Actions (Chrome & Edge headless)

▶️ Como Executar os Testes
🔧 Via Maven
Execução padrão
mvn clean test

Rodar com navegador específico
Chrome: mvn clean test -Dbrowser=chrome
Edge:mvn clean test -Dbrowser=edge

Executar com navegador visível (headless off)
Shellmvn clean test -Dheadless=false

📊 Relatório Allure
Após a execução:
mvn allure:serve
O navegador abrirá automaticamente o relatório interativo.

☁️ CI — GitHub Actions
O pipeline em .github/workflows/ci.yml executa:
Build + testes
Execução no Chrome e Edge (headless)
Upload automático dos artefatos Allure
Ambiente automatizado para PRs e pushes

🛣 Roadmap (próximos passos)
 Selenium Grid (Docker)
 Testes visuais (Shutterbug / AShot)
 Relatórios combinados (Allure + Extent)
 Testes de regressão com paralelismo expandido
 Suporte a Firefox
 Pipeline com matriz: {chrome, edge, firefox}

👩🏻‍💻 Autora
Luana Ferreira Santos
QA Automation | SDET
Projeto desenvolvido para estudos, portfólio e evolução profissional.
