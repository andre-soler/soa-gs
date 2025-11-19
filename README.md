GS Project — API REST com Spring Boot + JWT + CRUD Completo
📌 Descrição do Projeto

Este projeto é uma API REST desenvolvida em Spring Boot, utilizando Spring Security + JWT para autenticação e autorização.
A API possui módulos de usuários, autenticação e produtos, incluindo:

Cadastro e autenticação de usuários (com senha criptografada)

Geração e validação de Tokens JWT

CRUD completo de produtos

Controle de acesso por roles (ADMIN / USER)

Tratamento global de exceções

Uso de DTOs e boas práticas de camadas (Controller / Service / Repository)

🛠️ Tecnologias Utilizadas

Java 17+

Spring Boot 3.x

Spring Web

Spring Data JPA

Spring Security

MySQL

JWT (JSON Web Token – jjwt)

Lombok

📦 Arquitetura do Projeto
src/
 └── main/java/com/gs/gs_project/
        ├── config/       -> Configurações do Spring Security
        ├── controllers/  -> Endpoints da API
        ├── dto/          -> Objetos de transferência de dados
        ├── entities/     -> Entidades JPA
        ├── enums/        -> Enum de Roles (ADMIN/USER)
        ├── exceptions/   -> Tratamento global de erros
        ├── repositories/ -> Interfaces JPA
        ├── security/     -> JWT + filtro + utilitários
        ├── service/      -> Regras de negócio
        └── GsProjectApplication.java

🗄️ Configuração do Banco de Dados

banco:

CREATE DATABASE gs_project;


No arquivo application.properties, configurar:

spring.datasource.url=jdbc:mysql://localhost:3306/gs_project
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

🔐 Segurança (JWT)

A segurança funciona da seguinte forma:

O usuário envia email + senha para /auth/login.

A aplicação valida os dados.

Gera um token JWT com:

email

role (ADMIN/USER)

expiração

As rotas protegidas exigem o cabeçalho:

Authorization: Bearer seu_token_aqui


A validação é feita pelo JwtAuthenticationFilter.

📮 Endpoints da API
🔓 Rotas Públicas
Cadastro de usuário
POST /usuarios


Body:

{
  "nome": "João Silva",
  "email": "joao@email.com",
  "senha": "1234",
  "perfil": "ADMIN"
}

Login
POST /auth/login


Body:

{
  "email": "joao@email.com",
  "senha": "1234"
}


Retorno:

Bearer seu_token_jwt_aqui

🔒 Rotas Protegidas
Listar produtos
GET /products
Authorization: Bearer TOKEN_AQUI

Buscar por ID
GET /products/{id}
Authorization: Bearer TOKEN_AQUI

Criar produto (ADMIN)
POST /products
Authorization: Bearer TOKEN_AQUI


Body:

{
  "name": "Café Premium",
  "price": 15.90,
  "quantity": 50
}

Atualizar produto
PUT /products/{id}
Authorization: Bearer TOKEN_AQUI

Remover produto
DELETE /products/{id}
Authorization: Bearer TOKEN_AQUI

🧪 Como Testar no Postman
1️⃣ Criar um usuário

Método: POST

URL: http://localhost:8080/usuarios

Preencha o JSON e envie

2️⃣ Fazer login

Método: POST

URL: http://localhost:8080/auth/login

Envie email + senha

Copie o token retornado

3️⃣ Testar rotas protegidas

Clique em Authorization

Tipo: Bearer Token

Cole o token

Agora todas as rotas protegidas funcionarão.

⚠️ Tratamento Global de Erros

Exemplos de respostas:

Email já existente:
{
  "erro": "Validação",
  "mensagem": "E-mail já está em uso",
  "status": 409,
  "timestamp": "2025-01-20T10:00:00Z"
}

Token inválido:
{
  "error": "Token inválido ou expirado"
}

📌 Melhorias Possíveis (opcional)
