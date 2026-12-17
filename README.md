# Lumini

Plataforma de aprendizagem de Matemática e Física com proposta de gamificação, inspirada em elementos de plataformas como o Duolingo. Entre os recursos planejados estão XP e ranking.

O projeto está em desenvolvimento, e este repositório contém o back-end: uma API REST para cadastro, listagem e consulta de aulas.

## Visão do projeto

O objetivo é que o estudante aprenda Matemática e Física em lições curtas e ganhe XP ao avançar, com ranking entre os usuários. A construção começa pelo back-end, e a gamificação ainda não está implementada. O que existe hoje e o que está planejado estão separados abaixo.

## Funcionalidades atuais

- Cadastrar uma aula com sua descrição.
- Listar todas as aulas cadastradas.
- Consultar uma aula pelo identificador.
- Persistir os dados em um banco de dados MySQL.

## Tecnologias

- Java 25
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- MySQL
- Gradle Wrapper
- Lombok

## Pré-requisitos

- JDK 25 instalado e disponível no `PATH`.
- MySQL em execução.
- Git, caso queira clonar o repositório.

O Gradle Wrapper já está incluído; não é necessário instalar o Gradle separadamente.

## Como executar

1. Clone o repositório e entre na pasta do projeto:

```bash
git clone https://github.com/leonidassc/Lumini.git
cd Lumini
```

2. Crie o banco de dados no MySQL:

```sql
CREATE DATABASE lumini;
```

3. Defina a senha do seu MySQL. No PowerShell:

```powershell
$env:DB_PASSWORD = "sua_senha"
```

O usuário padrão é `root`. Se o seu for outro, altere o `application.properties`.

4. Inicie a aplicação:

```powershell
.\gradlew.bat bootRun
```

A API ficará disponível em `http://localhost:8080`.

## Endpoints

Todos os endpoints começam com `/api/v1/lessons`.

### Criar aula

`POST /api/v1/lessons`

Corpo da requisição:

```json
{
  "description": "Introdução à álgebra"
}
```

Exemplo:

```bash
curl -X POST http://localhost:8080/api/v1/lessons \
  -H "Content-Type: application/json" \
  -d "{\"description\":\"Introdução à álgebra\"}"
```

Resposta: `201 Created`.

```json
{
  "id": 1,
  "description": "Introdução à álgebra"
}
```

### Listar aulas

`GET /api/v1/lessons`

Exemplo:

```bash
curl http://localhost:8080/api/v1/lessons
```

Resposta: `200 OK`.

```json
[
  {
    "id": 1,
    "description": "Introdução à álgebra"
  }
]
```

Quando não houver aulas cadastradas, a resposta será uma lista vazia (`[]`).

### Buscar aula por ID

`GET /api/v1/lessons/{id}`

Exemplo:

```bash
curl http://localhost:8080/api/v1/lessons/1
```

Resposta: `200 OK`, com o objeto da aula no mesmo formato apresentado na criação.

## Arquitetura

A aplicação utiliza uma organização em camadas, com separação de responsabilidades inspirada em conceitos de Clean Architecture.

O diagrama apresenta o fluxo de uma requisição pelas principais camadas da aplicação, desde o Controller até o Repository e o MySQL, mantendo o domínio isolado dos detalhes de persistência.

<p align="center">
  <img src="assets/diagrama-arquitetura.png"
       alt="Arquitetura em camadas do Lumini"
       width="750">
</p>
## Estrutura do projeto 

```text
src/
└── main/
    ├── java/com/example/lumini/
    │   ├── controllers/ 
    │   ├── domain/       
    │   ├── entities/     
    │   ├── gateways/     
    │   ├── repositories/ 
    │   └── usecases/     
    └── resources/
        └── application.properties
```

## Sobre o desenvolvimento

Projeto colaborativo, desenvolvido em pareamento com um amigo desenvolvedor.
Ele orientou a arquitetura, eu escrevi o código durante as sessões e implementei uma parte sozinho.

## Estado atual

A API implementa criação e consulta de aulas. A tabela é gerenciada pelo Hibernate usando a configuração atual do projeto; o banco de dados `lumini` precisa existir antes de iniciar a aplicação.

## Planejado

- Tratamento de erro `404 Not Found` ao buscar uma aula inexistente.
- Endpoints para atualizar e excluir aulas.
- Gamificação: XP por lição concluída e ranking de usuários.