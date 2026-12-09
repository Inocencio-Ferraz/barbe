# 💈 Barbe API

<div align="center">

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Authentication-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)

**API REST para gerenciamento de uma barbearia**

</div>

---

## 📌 Sobre o projeto

O **Barbe API** é uma aplicação backend desenvolvida para gerenciar as operações de uma barbearia, permitindo o cadastro de clientes, barbeiros e o controle de agendamentos.

A aplicação possui autenticação com JWT, persistência de dados em PostgreSQL e regras de negócio para gerenciamento dos horários e serviços oferecidos.

## 🚀 Funcionalidades

- **Clientes:** cadastro, consulta, listagem e exclusão.
- **Barbeiros:** cadastro, consulta, listagem e exclusão.
- **Agendamentos:** criação, consulta, listagem e exclusão.
- **Cálculo automático:** determinação do valor total e da duração dos serviços selecionados.
- **Controle de horários:** validação do horário de funcionamento da barbearia.
- **Prevenção de conflitos:** verificação de disponibilidade do barbeiro antes de confirmar um agendamento.
- **Autenticação JWT:** geração e validação de tokens para acesso aos endpoints protegidos.
- **Documentação:** integração com Swagger/OpenAPI.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java 17 | Linguagem de programação |
| Spring Boot | Estrutura da aplicação |
| Spring Web MVC | Criação dos endpoints REST |
| Spring Data JPA | Persistência e acesso aos dados |
| Spring Security | Segurança e autenticação |
| PostgreSQL | Banco de dados relacional |
| JWT | Autenticação baseada em tokens |
| Swagger / OpenAPI | Documentação da API |
| Maven | Gerenciamento de dependências |

## 📂 Estrutura do projeto

```text
src/
 ├── main/
 │   └── java/
 │       └── br/edu/cursosifpb/barbeariaIFPB/
 │           ├── configuration/
 │           ├── controller/
 │           ├── dto/
 │           ├── exception/
 │           ├── model/
 │           ├── repository/
 │           └── service/
 └── test/
```

**Organização:**
- `configuration`: configurações de segurança, JWT e Swagger.
- `controller`: endpoints da API.
- `dto`: objetos de transferência de dados.
- `exception`: tratamento global de exceções.
- `model`: entidades e modelos do sistema.
- `repository`: acesso ao banco de dados.
- `service`: regras de negócio e processamento.

## 🔗 Endpoints principais

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/auth/login` | Autenticação |
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{id}` | Buscar cliente |
| DELETE | `/clientes/{id}` | Excluir cliente |
| POST | `/barbeiros` | Cadastrar barbeiro |
| GET | `/barbeiros` | Listar barbeiros |
| GET | `/barbeiros/{id}` | Buscar barbeiro |
| DELETE | `/barbeiros/{id}` | Excluir barbeiro |
| POST | `/agendamentos` | Criar agendamento |
| GET | `/agendamentos` | Listar agendamentos |
| GET | `/agendamentos/{id}` | Buscar agendamento |
| DELETE | `/agendamentos/{id}` | Excluir agendamento |

## 🔐 Autenticação

A API utiliza Spring Security e JSON Web Token (JWT) para controlar o acesso aos recursos protegidos.

O fluxo de autenticação funciona da seguinte maneira:

1. O usuário realiza login através do endpoint `/auth/login`.
2. A aplicação valida as credenciais.
3. Um token JWT é gerado.
4. O token deve ser enviado no cabeçalho `Authorization` das requisições protegidas.

```http
Authorization: Bearer SEU_TOKEN
```

## ⚙️ Como executar

**Pré-requisitos:**
- Java 17 ou superior.
- PostgreSQL.
- Git.

**1. Clone o repositório**

```bash
git clone https://github.com/Inocencio-Ferraz/barbe.git
```

**2. Entre na pasta do projeto**

```bash
cd barbe
```

**3. Configure o banco de dados**

Configure a conexão com o PostgreSQL nas propriedades da aplicação, incluindo endereço, banco de dados, usuário e senha.

Configure também a chave JWT de forma segura, fora do código-fonte.

**4. Execute a aplicação**

Linux:
```bash
./mvnw spring-boot:run
```

Windows:
```bash
mvnw.cmd spring-boot:run
```

## 📖 Documentação da API

Após iniciar a aplicação, a documentação interativa pode ser acessada pelo Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## 👨‍💻 Desenvolvedores

**Inocêncio Neto e Clébio Luis**

Projeto desenvolvido utilizando Java e Spring Boot.

---

<div align="center">

💈 **Barbe API** 

Desenvolvimento backend | Java | Spring Boot

</div>
