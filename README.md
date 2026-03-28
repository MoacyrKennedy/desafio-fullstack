# Desafio Fullstack - Gestão de Benefícios 🚀

Sistema robusto para gestão e transferência de benefícios, utilizando uma arquitetura multimodular que integra o ecossistema **Jakarta EE (EJB)** com a agilidade do **Spring Boot 3** e a reatividade do **Angular 18**.

## 🏗️ Arquitetura do Projeto

O projeto foi desenhado seguindo padrões de mercado para sistemas corporativos, dividido em três camadas principais:

* **`ejb-module`**: Core do negócio. Contém as entidades JPA e o serviço EJB (`BeneficioEjbService`) responsável pela lógica de transferência, garantindo a integridade dos dados e regras de saldo.
* **`backend-module`**: Camada de exposição. Um projeto Spring Boot que atua como adaptador, expondo os serviços do EJB via API REST e fornecendo documentação automática.
* **`frontend`**: Interface Single Page Application (SPA) em Angular para interação do usuário em tempo real.

## 🛠️ Tecnologias Utilizadas

* **Backend**: Java 17, Spring Boot 3.2.5, Jakarta EJB 10, JPA/Hibernate, H2 Database.
* **Frontend**: Angular 18, TypeScript, CSS3 (Responsivo).
* **Documentação**: OpenAPI 3 / Swagger UI.
* **Testes**: JUnit 5, Mockito, MockMvc.

## 🚀 Como Executar o Projeto

### Pré-requisitos
* Java 17+
* Maven 3.8+
* Node.js & NPM (para o frontend)

### 1. Build e Testes do Backend
Na raiz do projeto, execute o comando para compilar e validar todos os módulos:
\`\`\`bash
mvn clean install test
\`\`\`

### 2. Rodar o Servidor (Spring Boot)
Entre no módulo backend e inicie a aplicação:
\`\`\`bash
cd backend-module
mvn spring-boot:run
\`\`\`
O servidor estará disponível em: \`http://localhost:8080\`

### 3. Rodar o Frontend (Angular)
Em outro terminal, na pasta frontend:
\`\`\`bash
cd frontend
npm install
npm start
\`\`\`
Acesse a interface em: \`http://localhost:4200\`

## 📖 Documentação da API (Swagger)

Com o backend rodando, a documentação interativa dos endpoints (OpenAPI) pode ser acessada em:
👉 [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## 🧪 Diferenciais Implementados

* **Transacionalidade Híbrida**: Configuração de contexto transacional do Spring sobrepondo serviços EJB para garantir persistência correta no banco H2.
* **Precisão Financeira**: Uso estrito de \`BigDecimal\` para cálculos de saldo, evitando erros de arredondamento de ponto flutuante.
* **Fail-Fast**: Validação rigorosa de saldo insuficiente antes de qualquer operação de débito.
* **Testes Automatizados**: Cobertura de testes unitários para a lógica de negócio (EJB) e testes de integração de borda (Controller).

---
Desenvolvido por **Moacyr Kennedy** como parte de desafio técnico para Engenharia de Software.
