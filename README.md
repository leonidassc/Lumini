# Lumini

API REST para organizar aulas de matemática e física. O projeto está em desenvolvimento e, atualmente, permite cadastrar aulas e consultar uma aula específica ou a lista completa.

## Funcionalidades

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
   git clone https://github.com/leonidassc/Lumina.git
   cd Lumina
   ```

2. Crie o banco de dados no MySQL:

   ```sql
   CREATE DATABASE lumini;
   ```

3. Configure as variáveis de ambiente da conexão. No PowerShell:

   ```powershell
   $env:SPRING_DATASOURCE_URL = "jdbc:mysql://localhost:3306/lumini?allowPublicKeyRetrieval=true&useSSL=false"
   $env:SPRING_DATASOURCE_USERNAME = "root"
   $env:SPRING_DATASOURCE_PASSWORD = "sua_senha"
   ```

   Ajuste usuário e senha conforme a configuração do seu MySQL. O Spring Boot também pode receber essas configurações por outros mecanismos de configuração de ambiente.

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

## Testes

Execute os testes automatizados com:

```powershell
.\gradlew.bat test
```

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/example/lumini/
│   │   ├── controllers/  # Endpoints REST e objetos de requisição/resposta
│   │   ├── domain/       # Modelo de domínio
│   │   ├── entities/     # Entidades persistidas pelo JPA
│   │   ├── gateways/     # Integração entre casos de uso e repositório
│   │   ├── repositories/ # Acesso aos dados
│   │   └── usecases/     # Operações da aplicação
│   └── resources/
│       └── application.properties
└── test/
    └── java/             # Testes automatizados
```

## Estado atual

A API implementa criação e consulta de aulas. Ainda não há endpoints para atualizar ou excluir aulas. A tabela é gerenciada pelo Hibernate usando a configuração atual do projeto; o banco de dados `lumini` precisa existir antes de iniciar a aplicação.
