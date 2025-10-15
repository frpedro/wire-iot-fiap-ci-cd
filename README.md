# Wire IOT - Automação DevOps com CI/CD

Este projeto implementa um ciclo de vida **DevOps** completo para uma aplicação **Java Spring Boot**, automatizando os processos de *build*, *teste* e *deploy* em múltiplos ambientes na nuvem **AWS**. O objetivo foi aplicar práticas modernas de **CI/CD** (Integração Contínua/Entrega Contínua) para garantir agilidade, robustez e segurança, simulando um ambiente de produção real.

## 🚀 Tecnologias Utilizadas

| Categoria | Tecnologia | Detalhes |
| :--- | :--- | :--- |
| **Linguagem & Framework** | Java 17, Spring Boot 3.4.5 | Backend da aplicação. |
| **Banco de Dados** | PostgreSQL | Gerenciado via **AWS RDS** (Relational Database Service). |
| **Build & Dependências** | Apache Maven | Ferramenta de gestão de projetos e dependências. |
| **Testes** | JUnit 5 & Mockito | Frameworks para testes unitários. |
| **Containerização** | Docker | Criação de imagens leves e portáteis. |
| **Orquestração Local** | Docker Compose | Facilita a execução local da aplicação e do banco de dados. |
| **Plataforma de CI/CD** | **GitHub Actions** | Orquestração de todo o pipeline de CI/CD. |
| **Cloud & Deploy** | **AWS Elastic Beanstalk** | Serviço de PaaS (Platform as a Service) para deploy na AWS. |

---

## 🐳 Como Executar Localmente com Docker

Para executar a aplicação em seu ambiente local, garantindo a mesma base que é usada na nuvem, siga os passos abaixo.

**Pré-requisitos:**
*   Docker e Docker Compose instalados.

**Passos:**

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/frpedro/wire-iot
    cd wire-iot
    ```

2.  **Configure as Variáveis de Ambiente:**
    O arquivo `docker-compose.yml` está configurado para usar as credenciais do banco de dados AWS RDS. Certifique-se de que os valores estão corretos ou ajuste-os para um banco de dados local.

3.  **Suba os contêineres:**
    Execute o comando abaixo na raiz do projeto. Ele irá construir a imagem Docker (se ainda não existir) e iniciar a aplicação.
    ```bash
    docker-compose up --build
    ```
    A flag `--build` força a reconstrução da imagem, garantindo que as últimas alterações do código sejam utilizadas.

4.  **Acesse a aplicação:**
    Após a inicialização, a aplicação estará disponível em `http://localhost:8080`. Você pode acessar a documentação da API via Swagger em:
    `http://localhost:8080/swagger-ui.html`

---

## 🏗️ Containerização com Docker

A containerização foi projetada para criar um artefato leve, seguro e performático, utilizando as melhores práticas de *Multi-Stage Builds*.

### Estratégias Adotadas no Dockerfile

*   **Multi-Stage Builds:** O `Dockerfile` utiliza dois estágios. O primeiro (`build`) usa uma imagem Maven completa para compilar o código Java e gerar o `.jar`. O segundo estágio (`final`) usa uma imagem JRE (Java Runtime Environment) mínima, que não contém ferramentas de build, resultando em uma imagem final significativamente menor e mais segura.
*   **Otimização de Cache de Camadas:** A ordem dos comandos `COPY` foi estratégica. O `pom.xml` é copiado e as dependências são baixadas *antes* de copiar o código-fonte (`src`). Como as dependências mudam com menos frequência que o código, o Docker reutiliza a camada de dependências em cache na maioria dos builds, acelerando drasticamente o processo.
*   **Execução de Testes na Pipeline:** A flag `-DskipTests` é usada durante o `mvn package` no Dockerfile. Isso é intencional, pois a responsabilidade de validar a qualidade do código através de testes foi delegada para uma etapa dedicada e automatizada na pipeline de CI/CD, garantindo que o build da imagem seja rápido e focado apenas em empacotar a aplicação.

### Conteúdo do `Dockerfile`

```dockerfile
# ESTÁGIO 1: Build com Maven
FROM maven:3.9.6-eclipse-temurin-17-focal AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn package -DskipTests

# ESTÁGIO 2: Imagem final com JRE
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /app/target/wire-iot-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar", "--server.port=8080"]
```

---

## 🔄 Pipeline CI/CD com GitHub Actions

A automação do ciclo de vida da aplicação é gerenciada pelo **GitHub Actions**, orquestrando um fluxo de trabalho profissional baseado em *branches*.

### Ferramentas e Lógica do Fluxo

*   **Ferramenta:** GitHub Actions, escolhida pela sua integração nativa com o repositório GitHub, eliminando a necessidade de uma ferramenta externa.
*   **Gatilhos (Triggers):** O pipeline é acionado automaticamente a cada `push` nas branches `dev` e `main`.
*   **Fluxo de GitFlow Simplificado:**
    *   **Desenvolvimento:** O trabalho é feito em *feature branches* criadas a partir da `dev`.
    *   **Staging:** Um *Pull Request* da *feature branch* para a `dev`, ao ser aprovado e mesclado, dispara o deploy automático para o ambiente de **Staging**. Este ambiente serve para homologação e testes integrados.
    *   **Produção:** Após a validação em Staging, um *Pull Request* da `dev` para a `main`, ao ser mesclado, dispara o deploy automático para o ambiente de **Produção**.

### Etapas do Pipeline

O pipeline é composto por dois jobs principais, executados sequencialmente:

1.  **Build & Test (`build-and-test`):**
    *   O código é clonado.
    *   O ambiente Java 17 é configurado.
    *   Todos os testes unitários são executados com o comando `./mvnw test`.
    *   **Regra de Qualidade:** Se qualquer teste falhar, a pipeline é interrompida, garantindo que código com defeito não prossiga.

2.  **Deploy (`deploy`):**
    *   Este job só executa se o job `build-and-test` for bem-sucedido (`needs: build-and-test`).
    *   As credenciais da AWS são configuradas de forma segura via **GitHub Secrets**.
    *   Um pacote `.zip` contendo o código-fonte e os arquivos de configuração do Docker é gerado.
    *   **Lógica Condicional de Deploy:** Uma estrutura `if` verifica qual branch acionou o pipeline:
        *   Se for a `dev`, o deploy é feito no ambiente de **Staging** do Elastic Beanstalk.
        *   Se for a `main`, o deploy é feito no ambiente de **Produção**.

---

## 🖼️ Prints do Funcionamento (Evidências)

1. **Pipeline do GitHub Actions em Execução (Sucesso):**
   
    <img width="530" height="470" alt="Image" src="https://github.com/user-attachments/assets/44e7913a-71b9-4972-940a-f04f1f154018" />
    <img width="388" height="496" alt="Image" src="https://github.com/user-attachments/assets/98aea844-978f-4b2b-83b4-fc54d8311518" />
    <img width="602" height="221" alt="Image" src="https://github.com/user-attachments/assets/3234f0e9-d235-4893-88ec-67e9b13620ce" />

3.  **Ambiente de Staging Funcionando:**
    <img width="1593" height="677" alt="Image" src="https://github.com/user-attachments/assets/15cde459-a36f-46f4-ac4d-d5476d171469" />

4.  **Ambiente de Produção Funcionando:**
    <img width="1606" height="649" alt="Image" src="https://github.com/user-attachments/assets/05399466-a2f1-497c-a4ce-f3bf8dcd2f42" />

5.  **Testes Automatizados na Pipeline:**
    <img width="1086" height="928" alt="Image" src="https://github.com/user-attachments/assets/7277d386-bbdf-4229-83d8-a70a850295ea" />
