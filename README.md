# Mercado API 🛒

Uma API REST completa e profissional desenvolvida em **Java com Spring Boot** para o gerenciamento de produtos de um mercado. O projeto conta com persistência em banco de dados relacional e tratamento inteligente de exceções.

## 🚀 Funcionalidades

* **CRUD Completo de Produtos:**
    * Listagem de todos os produtos (`GET`).
    * Busca detalhada por ID (`GET`).
    * Cadastro de novos produtos (`POST`).
    * Atualização de dados de produtos existentes (`PUT`).
    * Exclusão de produtos com segurança (`DELETE`).
* **Tratamento de Exceções Avançado:** Interceptação automática de erros (como buscar ou deletar um ID inexistente), retornando mensagens claras e o status HTTP correto (`404 Not Found`) para o cliente.
* **Segurança de Credenciais:** Uso de variáveis de ambiente para proteção de dados sensíveis (como senhas de banco de dados).

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 17+
* **Framework:** Spring Boot 3+
* **Persistência:** Spring Data JPA / Hibernate
* **Banco de Dados:** PostgreSQL
* **Ferramenta de Testes de API:** Postman

## 📋 Arquitetura do Projeto

O projeto segue o padrão de mercado dividido em camadas claras de responsabilidade:
1. **Entity (`Produto`):** Mapeamento das tabelas do banco de dados.
2. **Repository (`ProdutoRepository`):** Comunicação direta e consultas ao banco de dados.
3. **Service (`ProdutosService`):** Onde residem as regras de negócio e validações.
4. **Controller (`ProdutoController`):** Exposição dos endpoints HTTP e tratamento final de erros (`@ExceptionHandler`).

## ⚙️ Como Executar o Projeto Localmente

### 1. Pré-requisitos
* Ter o Java 17 (ou superior) instalado.
* Ter o PostgreSQL rodando localmente com um banco de dados chamado `db_produto`.

### 2. Configurar a Variável de Ambiente
Para proteger o acesso ao banco de dados, o projeto utiliza a variável `${DB_PASSWORD}` no `application.properties`.

**No IntelliJ IDEA:**
1. Clique na lista de configurações de execução (ao lado do botão Play verde) e selecione **Edit Configurations...**.
2. Clique em **Modify options** e ative a opção **Environment variables**.
3. Adicione a variável:
    * **Nome:** `DB_PASSWORD`
    * **Valor:** *A senha do seu banco de dados PostgreSQL*
4. Clique em **Apply** e **OK**.

### 3. Executar
Abra a classe principal `MercadoApplication` e clique em **Run** (Play). O Hibernate criará as tabelas automaticamente (`ddl-auto=update`) e o servidor Tomcat subirá na porta `8080`.

## endpoints da API

* **Listar Produtos:** `GET http://localhost:8080/produtos/listar`
* **Buscar por ID:** `GET http://localhost:8080/produtos/listar/{id}`
* **Criar Produto:** `POST http://localhost:8080/produtos`
* **Atualizar Produto:** `PUT http://localhost:8080/produtos/{id}`
* **Deletar Produto:** `DELETE http://localhost:8080/produtos/{id}`

---
Desenvolvido como parte do aprendizado prático em engenharia de software com o ecossistema Spring!