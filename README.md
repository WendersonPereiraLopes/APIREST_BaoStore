# 🥟 API REST - Baozi Store

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.0-green?style=for-the-badge&logo=spring) ![MySQL](https://img.shields.io/badge/MySQL-8.0.46-blue?style=for-the-badge&logo=mysql) ![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)

Este repositório contém o código-fonte da API REST desenvolvida para a **Baozi Store**, uma pequena empresa de pão chinês. O sistema foi criado para melhorar a organização do negócio, permitindo o controle eficiente de clientes, produtos e pedidos.

## 📌 Sobre o Projeto
A API foi construída seguindo os princípios da arquitetura REST. Ela permite o gerenciamento completo (cadastro, listagem, consulta por ID e exclusão) das três principais entidades do sistema: **Clientes**, **Produtos** e **Pedidos**.

A entidade `Pedido` centraliza a operação comercial por meio de relacionamentos `@ManyToOne`, vinculando o cliente ao produto escolhido e registrando a quantidade exata solicitada na venda.

## 🛠 Tecnologias Utilizadas
* **Linguagem:** Java (OpenJDK 21)
* **Framework Principal:** Spring Boot (Web e Dev Tools)
* **Persistência de Dados:** Spring Data JPA / Hibernate
* **Banco de Dados Relacional:** MySQL
* **Arquitetura:** Padrão MVC em camadas (`model`, `repository`, `controller`)
* **Formato de Comunicação:** JSON (JavaScript Object Notation)
* **Ferramenta de Teste:** Postman
* **IDE:** Eclipse

## 🗄️ Modelo de Dados (Entidades)

A aplicação é composta por três entidades mapeadas no banco de dados. O `id` de todas as entidades é gerado automaticamente pelo banco (`GenerationType.IDENTITY`).

| Entidade | Atributo | Tipo | Descrição |
| :--- | :--- | :--- | :--- |
| **Cliente** | `id` | Long | Identificador único (Chave Primária / AUTO_INCREMENT) |
| | `nome` | String | Nome completo do cliente (ex.: Wenderson3277863) |
| | `clienteDesde` | LocalDate | Data de cadastro do cliente no sistema |
| **Produto** | `id` | Long | Identificador único (Chave Primária / AUTO_INCREMENT) |
| | `nome` | String | Nome do pão chinês (ex.: Bao de Vegetais) |
| | `preco` | BigDecimal | Valor unitário do produto |
| | `estoque` | Boolean | Indica disponibilidade em estoque (true / false) |
| **Pedido** | `id` | Long | Identificador único (Chave Primária / AUTO_INCREMENT) |
| | `cliente` | Cliente | Referência ao cliente que realizou a compra (Chave Estrangeira) |
| | `produto` | Produto | Referência ao produto adquirido (Chave Estrangeira) |
| | `quantidade` | Integer | Quantidade de unidades solicitadas no pedido |

---

## 🌐 Endpoints da API

A URL base para comunicação local com a API é: `http://localhost:8080`

### 👥 Gestão de Clientes
| Método | Endpoint | Descrição da Operação |
| :--- | :--- | :--- |
| `POST` | `/clientes` | Cadastra um novo cliente no sistema |
| `GET` | `/clientes` | Retorna a lista de todos os clientes |
| `GET` | `/clientes/{id}` | Consulta um cliente específico pelo ID |
| `DELETE` | `/clientes/{id}` | Remove um cliente pelo ID |

### 📦 Gestão de Produtos
| Método | Endpoint | Descrição da Operação |
| :--- | :--- | :--- |
| `POST` | `/produtos` | Cadastra um novo produto no sistema |
| `GET` | `/produtos` | Retorna a lista de todos os produtos |
| `GET` | `/produtos/{id}` | Consulta um produto específico pelo ID |
| `DELETE` | `/produtos/{id}` | Remove um produto pelo ID |

### 🛒 Gestão de Pedidos
| Método | Endpoint | Descrição da Operação |
| :--- | :--- | :--- |
| `POST` | `/pedidos` | Registra um novo pedido de compra no sistema |
| `GET` | `/pedidos` | Retorna a lista de todos os pedidos |
| `GET` | `/pedidos/{id}` | Consulta um pedido específico pelo ID |
| `DELETE` | `/pedidos/{id}` | Remove um pedido pelo ID |

## 🚀 Como Executar o Projeto

### Pré-requisitos
* Java 21 (ou superior) instalado.
* MySQL instalado e em execução.
* Maven (ou use o wrapper do Eclipse/Spring Boot).
* Postman (para testar os endpoints).

### Passo a Passo
1. Clone este repositório para a sua máquina local:
   ```bash
   git clone https://github.com/seu-usuario/seu-repositorio.git
   ```
2. Abra o projeto na sua IDE (Eclipse, IntelliJ, VS Code, etc.).

3. No arquivo `src/main/resources/application.properties`, configure as credenciais do seu banco de dados:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/rest_lojabao?createDatabaseIfNotExist=true
spring.datasource.username= {seu_usário}
spring.datasource.password= {sua_senha}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```
4. Execute a classe principal da aplicação (anotada com `@SpringBootApplication`).

5. O servidor iniciará na porta `8080`.

## 🧪 Testes e Validação

Os testes funcionais foram realizados via Postman, verificando o envio e recebimento de dados em formato JSON, bem como os códigos de status HTTP.

Devido à estratégia de relacionamento `@ManyToOne` adotada na entidade `Pedido`, é necessário seguir uma ordem operacional para os testes:

1. Cadastrar e listar/consultar o Cliente e o Produto.

**Exemplo Cliente:**

```JSON
    {
        "nome" : "João",
        "clienteDesde" : "2026-11-27"
    }
```
**Exemplo Produto:**

```JSON
    {
        "nome" : "Bao de Vegetais",
        "preco" : 4.50,
        "estoque": true
    }
```

2. Registrar e consultar o Pedido (passando os IDs de cliente e produto no corpo da requisição POST).

**Exemplo Pedido:**

```JSON
    {
        "cliente" : {"id": 1},
        "produto" : {"Id": 1},
        "quantidade": 5
    }
```
3. Excluir os registros na ordem inversa às dependências de chave estrangeira: primeiro o Pedido, depois o Produto e, por fim, o Cliente.

## 📄 Licença

Este projeto está licenciado sob a **Licença MIT**. Isso significa que você pode usar, copiar, modificar, mesclar, publicar, distribuir, sublicenciar e/ou vender cópias do software, desde que mantenha o aviso de direitos autorais. Consulte o arquivo [LICENSE](LICENSE) para obter mais detalhes.

---

<p align="center"> Desenvolvido por <b>Wênderson Pereira Lopes</b> para fins acadêmicos. </p>