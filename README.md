# 🤖 Nexum RPA Challenge - Cotação de Preços

Automação em Java desenvolvida para coletar os três menores preços de produtos no Mercado Livre e Casas Bahia, a partir de uma planilha de entrada.

## 🛠️ Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3.x** (Injeção de dependências e CommandLineRunner)
- **Selenium WebDriver** (Google Chrome em modo Headless)
- **Spring Data JPA & MySQL** (Persistência de Logs)
- **Apache POI** (Leitura e gravação do Excel)

## 🏗️ Arquitetura e Padrões Aplicados (Diferenciais)
- **S.O.L.I.D & Clean Code:** Separação de responsabilidades utilizando o padrão Factory para a criação de instâncias do WebDriver e Injeção de Dependências para os serviços de Scraping.
- **Estratégias Anti-Bot:** Implementação de rotação de User-Agents e navegação simulada (digitação em barras de busca) para mitigar bloqueios de WAF em e-commerces.
- **Testes Unitários:** Uso de JUnit 5 e Mockito isolando a regra de ordenação de preços da infraestrutura do Selenium.

## ⚙️ Pré-requisitos
Certifique-se de ter os seguintes itens instalados:
1. [Java JDK 17](https://adoptium.net/)
2. [Maven 3.8+](https://maven.apache.org/)
3. Banco de Dados MySQL na porta `3306`
4. Navegador Google Chrome atualizado.

## 🚀 Como Executar o Projeto

**1. Clone o repositório:**
bash
git clone [https://github.com/luizp777/rpatest.git](https://github.com/luizp777/rpatest.git)
cd rpatest
