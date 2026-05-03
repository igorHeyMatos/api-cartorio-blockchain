# 🏛️ Cartório Digital com Blockchain (Java)

Sistema backend desenvolvido em **Java puro**, utilizando **HttpServer**, **JDBC**, **MVC** e **simulação de Blockchain**, com foco em **segurança, rastreabilidade e integridade de dados**.

---

## 🚀 Sobre o Projeto

Este projeto simula um **cartório digital**, permitindo o cadastro e gerenciamento de usuários, com uma base preparada para evoluir para um sistema completo de registro de documentos com auditoria baseada em blockchain.

A aplicação expõe uma **API REST simples** utilizando `HttpServer`, sem frameworks como Spring, com o objetivo de demonstrar domínio dos fundamentos do backend.

---

## 🧠 Conceitos aplicados

* Arquitetura **MVC (Model-View-Controller)**
* **API REST** com Java puro
* **Serialização e Desserialização JSON** (Jackson)
* Persistência com **JDBC**
* Banco de dados **H2**
* Tratamento de **Exceções customizadas**
* Separação em camadas (**Controller, Service, Repository**)
* Preparação para **simulação de Blockchain**
* Padronização de respostas da API

---

## 🏗️ Estrutura do Projeto

```
src/
│
├── controllers      → Camada de entrada (HTTP)
├── services         → Regras de negócio
├── repositorys      → Acesso ao banco de dados (JDBC)
├── models           → Entidades do sistema
├── dto              → Objetos de resposta da API
├── utils            → Utilitários (respostas e exceções)
├── exceptions       → Exceções customizadas
├── dao              → Conexão com banco (ConnectionDB)
│
└── Main.java        → Inicialização do servidor
```

---

## ⚙️ Tecnologias Utilizadas

* Java 17
* Maven
* HttpServer (Java nativo)
* Jackson (JSON)
* H2 Database (banco em memória/arquivo)
* JDBC

---

## 📡 Endpoints disponíveis

### ➕ Criar usuário

**POST** `/usuarios`

```json
{
  "nome": "Usuario Teste",
  "cpf": "123.456.789-00",
  "idade": 25
}
```

---

### 📋 Listar usuários

**GET** `/usuarios`

---

## 📦 Exemplo de resposta

```json
{
  "sucesso": true,
  "mensagem": "Usuários listados com sucesso",
  "dados": [
    {
      "id": 1,
      "nome": "Usuario Teste",
      "cpf": "123.456.789-00",
      "idade": 25
    }
  ]
}
```

---

## ⚠️ Tratamento de Erros

A API possui tratamento centralizado de exceções:

* ❌ CPF duplicado
* ❌ Usuário menor de idade
* ❌ Erros internos

Exemplo:

```json
{
  "sucesso": false,
  "mensagem": "CPF já cadastrado",
  "dados": null
}
```

---

## 🔐 Banco de Dados

Banco utilizado: **H2**

Tabela criada automaticamente:

```sql
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255),
    cpf VARCHAR(14),
    idade INT
);
```

---

## ⛓️ Blockchain (Em desenvolvimento)

O projeto está sendo evoluído para incluir uma **simulação de blockchain**, onde:

* Cada ação (registro, alteração, validação)
* Será armazenada como um **bloco**
* Com **hash criptográfico**
* Garantindo **imutabilidade e rastreabilidade**

### Estrutura planejada do bloco:

```json
{
  "index": 1,
  "timestamp": "2026-05-01T22:00",
  "dados": { ... },
  "hashAnterior": "abc123",
  "hashAtual": "xyz999"
}
```

---

## 💡 Diferenciais do Projeto

✔ Sem uso de frameworks pesados
✔ Arquitetura limpa e organizada
✔ Base pronta para evolução real
✔ Simulação de conceitos modernos (Blockchain)
✔ Código focado em aprendizado e domínio técnico

---

## 🧑‍💻 Autor

Desenvolvido por **Igor Matos**