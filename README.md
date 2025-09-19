# fc-event-driven-architecture
Full Cycle Event Driven Architecture challange

Este repositório contém a solução para o desafio de **arquitetura orientada a eventos com microsserviços**.  
O objetivo é desenvolver um microsserviço que **consome eventos via Kafka** gerados pelo microsserviço **Wallet Core** e persiste os balances atualizados em seu próprio banco de dados, disponibilizando um endpoint para consulta.

## 🚀 Desafio

### Enunciado

> Desenvolva um microsserviço em sua linguagem de preferência que seja capaz de **receber via Kafka os eventos gerados pelo microsserviço "Wallet Core"** e **persistir no banco de dados os balances atualizados para cada conta**.  
> Crie um endpoint:  
> ```
> GET /balances/{account_id}
> ```
> que exibe o balance atualizado.

## 🐳 Como Rodar

Pré-requisitos:
- Docker
- Docker Compose

### 1. Subir todos os serviços
```bash
docker compose up -d --build
```

Isso irá subir:

- Zookeeper
- Kafka
- MySQL (Wallet Core)
- Postgres (Balance Core)
- Wallet Core (porta 8080)
- Balance Core (porta 3003)
- Control Center (UI Kafka, porta 9021)

### 2. Verificar se os containers estão ativos
```bash
docker ps
```

## 📡 Endpoints Disponíveis

### Balance Core

Consultar balance de uma conta

```http
GET http://localhost:3003/balances/{{account_id}}
```

⚙️ Acessar via swagger: http://localhost:3003/swagger-ui/index.html#/

## 🗄️ Banco de Dados

### Wallet Core

- Banco: wallet (MySQL)
- Dados fictícios populados no startup.

### Balance Core

- Banco: balance_core_pg (PostgreSQL)
- Tabelas criadas via Liquibase migrations.
- Dados de exemplo inseridos automaticamente.

## 🔌 Kafka

Tópicos criados automaticamente:
- balances
- transactions

Ambos são inicializados no primeiro startup através de script no container Kafka.

## ✅ Requisitos Atendidos

- [x] Microsserviço `balance-core` desenvolvido em **Java / Spring Boot**.
- [x] Comunicação assíncrona via **Apache Kafka**.
- [x] Persistência em banco de dados relacional (**PostgreSQL**).
- [x] Exposição de endpoint REST na porta **3003**.
- [x] Integração completa com o microsserviço **Wallet Core**.
- [x] Automação via **Docker Compose**:
  - Todos os serviços sobem com `docker compose up -d`.
  - Migrations executadas automaticamente.
  - Bases de dados populadas com dados fictícios.
- [ ] Arquivo `.http` para facilitar os testes via **IntelliJ / VS Code**.

Ao  invés do arquivo .http, foi gerado a documentação swagger, podendo ser accessada no link: 

⚙️ Acessar via swagger: http://localhost:3003/swagger-ui/index.html#/

## 🏗 Arquitetura

```bash

                   ┌───────────────────┐
                   │   Wallet Core     │
                   │  (Go + MySQL)     │
                   └───────┬───────────┘
                           │
                           │ Evento Kafka (balance updated)
                           ▼
                  ┌─────────────────────┐
                  │   Apache Kafka      │
                  │  + ZooKeeper        │
                  └────────┬────────────┘
                           │
                           │ Consome evento
                           ▼
               ┌───────────────────────────┐
               │    Balance Core           │
               │ (Java + Spring Boot + PG) │
               └──────────┬────────────────┘
                          │
                          ▼
                 ┌─────────────────┐
                 │  PostgreSQL     │
                 │  balances table │
                 └─────────────────┘

```

