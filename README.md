# 🧩 Desafio Pontta - Backend

**Sistema de gerenciamento de clientes e produtos**, desenvolvido como parte do desafio técnico da **Pontta**.  
A aplicação foi construída utilizando **Spring Boot 3**, com arquitetura limpa, genérica e reutilizável, permitindo fácil extensão para novas entidades e funcionalidades.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.5.7**
  - Spring Web
  - Spring Data JPA
  - Spring Validation
- **MySQL** (produção)
- **H2 Database** (testes)
- **Lombok**
- **ModelMapper**
- **Maven**

---

## 🏗️ Estrutura do Projeto

```
com.pontta.desafio
├── controller
│   ├── ClienteController
│   ├── ProdutoController
│   └── base/BaseController
│
├── entity
│   ├── Cliente
│   ├── Produto
│   └── base/AbstractEntity
│
├── repository
│   ├── ClienteRepository
│   └── ProdutoRepository
│
├── service
│   ├── ClienteService
│   ├── ProdutoService
│   └── base/BaseService
│
└── DesafioApplication.java
```

- **BaseController**: fornece endpoints genéricos (`findAll`, `findById`, `create`, `update`, `delete`).
- **BaseService**: implementa as operações CRUD com suporte a transações e paginação.
- **AbstractEntity**: contém os campos e comportamentos comuns de todas as entidades (`id`, `dataRegistro`, `dataAtualizacao`).
- **Cliente** e **Produto**: entidades principais com validações via Jakarta Validation.

---

## ⚙️ Endpoints Principais

### 🧍 Cliente
Base URL: `/api/cliente`

| Método | Endpoint | Descrição |
|:-------|:----------|:-----------|
| `GET` | `/api/cliente` | Lista todos os clientes (com paginação) |
| `GET` | `/api/cliente/{id}` | Busca cliente por ID |
| `POST` | `/api/cliente` | Cria um novo cliente |
| `PUT` | `/api/cliente/{id}` | Atualiza cliente existente |
| `DELETE` | `/api/cliente/{id}` | Remove um cliente |

### 📦 Produto
Base URL: `/api/produto`

| Método | Endpoint | Descrição |
|:-------|:----------|:-----------|
| `GET` | `/api/produto` | Lista todos os produtos (com paginação) |
| `GET` | `/api/produto/{id}` | Busca produto por ID |
| `POST` | `/api/produto` | Cria um novo produto |
| `PUT` | `/api/produto/{id}` | Atualiza produto existente |
| `DELETE` | `/api/produto/{id}` | Remove um produto |

---

## 🧠 Conceitos Aplicados

- **Herança e Reutilização:** Controllers e Services genéricos permitem adicionar novas entidades com mínimo código.
- **Boas Práticas REST:** Verbos HTTP corretos e respostas padronizadas (`ResponseEntity`).
- **Validação de Dados:** Campos obrigatórios e restrições de tamanho via anotações `@NotNull`, `@Size`, etc.
- **Auditoria Simples:** Datas automáticas de criação e atualização nas entidades.
- **Paginação:** Implementada com `Pageable` nativo do Spring Data JPA.

---

## 🧩 Como Executar o Projeto

### 🔧 Pré-requisitos
- Java 17+
- Maven 3.9+
- MySQL (ou usar o H2 para testes)

### ▶️ Passos

1. **Clonar o repositório**
   ```bash
   git clone https://github.com/seu-usuario/desafio-pontta.git
   cd desafio-pontta
   ```

2. **Configurar o banco de dados**  
   Edite o arquivo `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/desafio_pontta
   spring.datasource.username=root
   spring.datasource.password=senha
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Executar a aplicação**
   ```bash
   mvn spring-boot:run
   ```

4. **Testar os endpoints**  
   Acesse: [http://localhost:8080/api/cliente](http://localhost:8080/api/cliente)

---

## 📄 Licença

Este projeto foi desenvolvido exclusivamente para o **desafio técnico da Pontta**.  
Uso restrito e educativo.

---

### ✉️ Autor

**Nasser Othman**  
💼 Desafio Pontta - Backend  
📧 nothman09@gmail.com
