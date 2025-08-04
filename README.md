# 📦 ConsultCep API

API REST desenvolvida para desafio técnico. A aplicação realiza a consulta de CEPs por meio de uma API externa (mockada via WireMock), registra os acessos no banco de dados e segue os princípios de design em camadas e SOLID.

---

## 🔧 Tecnologias e Ferramentas

- Java 17
- Spring Boot
- Maven
- Docker e Docker Compose
- PostgreSQL
- WireMock
- JUnit 5

---

## 🎯 Funcionalidades

- Consulta de endereços via CEP
- Registro de logs de consulta no banco de dados
- Testes de integração com banco + API mockada

---

## 🔌 Endpoint da API

Consulta CEP:

```
GET http://localhost:8080/consult/cep/{cep}
```

Exemplo:
```
GET http://localhost:8080/consult/cep/01046925
```

---

## 🧪 Testes

Execute os testes com o comando:

```bash
mvn test
```

Inclui testes de integração com banco de dados e WireMock.

---

## 🐳 Como rodar com Docker

1. Inicie os containers:

```bash
docker-compose up -d
```

2. Suba a aplicação localmente:

```bash
./mvnw spring-boot:run
```

---

## 🗃️ Banco de Dados

Banco utilizado: **PostgreSQL**

As consultas realizadas são salvas na tabela `log`.

---

## 🧪 API Externa Mockada

A API ViaCEP foi simulada com o **WireMock** rodando via Docker. Os seguintes CEPs estão disponíveis como mocks:

| CEP        | Logradouro                     |
|------------|--------------------------------|
| 01046-925  | Rua Coronel Xavier de Toledo   |
| 01310-930  | Avenida Paulista                |
| 40301-110  | Rua dos Bandeirantes            |
| 70100-000  | Praça dos Três Poderes          |
| 88085-100  | Rodovia José Carlos Daux        |

---

## 🗺️ Arquitetura

A aplicação segue a seguinte estrutura:

- **Controller**: expõe o endpoint REST.
- **Service**: contém a lógica de negócios.
- **Repository**: interface com o banco de dados.
- **API Externa (ViaCEP)**: simulada via WireMock.
- **Docker Compose**: orquestra banco de dados e mock API.

---

## 📁 Estrutura do Projeto

```
src/
├── controller/
├── service/
├── repository/
├── model/
├── dto/
└── config/
```

---

## ✅ Checklist de Execução

- [x] Docker configurado (`docker-compose up`)
- [x] Mock API disponível (WireMock)
- [x] Banco de dados funcional (PostgreSQL)
- [x] Testes de integração passando
- [x] Endpoint `/consult/cep/{cep}` funcional

---

## 🚀 Inicialização rápida

```bash
# Subir banco e mock
docker-compose up -d

# Rodar aplicação
./mvnw spring-boot:run

# Testar endpoint
curl http://localhost:8080/consult/cep/01046925
```

---

## 📝 Licença

Este projeto é de uso exclusivo para fins do desafio técnico.