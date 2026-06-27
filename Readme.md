# 📲 SAP Integration Suite | Notificação de Faturamento Diário via Telegram

## 📖 Sobre o projeto

Este projeto demonstra um cenário de integração desenvolvido utilizando o **SAP Integration Suite (Cloud Integration)**.

O fluxo recebe um XML contendo informações de faturamento, utiliza um Script Groovy para calcular o faturamento total do dia e envia automaticamente uma notificação para um grupo do Telegram por meio da API oficial do Telegram Bot.

O objetivo deste projeto é demonstrar conhecimentos em desenvolvimento de iFlows, manipulação de XML, Groovy Script e integração com APIs REST.

---

## 🛠️ Tecnologias utilizadas

* SAP Integration Suite (Cloud Integration)
* SAP Business Technology Platform (SAP BTP)
* Groovy
* XML
* JSON
* HTTP Receiver Adapter
* Telegram Bot API
* CPI Helper

---

## 🔄 Fluxo da integração

**Integration Process:** **Relatório diário de vendas**

```text
Timer
   │
   ▼
Gerar XML
   │
   ▼
Calcular Faturamento
   │
   ▼
Montar Payload Telegram
   │
   ▼
End
   │
   ▼
Receiver (Telegram Bot API)
```

---

## 💼 Cenário

O fluxo executa as seguintes etapas:

* Gera um XML contendo informações de faturamento;
* Filtra apenas as faturas da data atual;
* Calcula automaticamente o faturamento diário;
* Gera um payload JSON;
* Envia a mensagem para um grupo do Telegram utilizando a API do Telegram.

---

## 📸 Demonstração

### Visão geral do iFlow

![iFlow](images/iflow-overview.png)

---

### Mensagem enviada ao Telegram

![Telegram](images/telegram-message.png)

---

### Execução com sucesso (CPI Helper)

![Trace](images/trace-success.png)

---

## 📂 Estrutura do projeto

```text
sap-ci-telegram-sales-notification

├── README.md
├── images
├── payloads
└── scripts
```

---

## 📜 Script Groovy

O script responsável pelo processamento do XML, cálculo do faturamento diário e geração do payload JSON está disponível em:

```text
scripts/telegramMessage.groovy
```

---

## 📄 XML de exemplo

O XML utilizado durante os testes está disponível em:

```text
payloads/sample-input.xml
```

---

## 📱 Exemplo da mensagem enviada ao Telegram

```text
O faturamento total do dia 2026-06-27 é do valor de: 7000.00
```

---

## 🚀 Funcionalidades

* Leitura de XML
* Processamento utilizando Groovy
* Manipulação de XML com XmlSlurper
* Cálculo do faturamento diário
* Geração de JSON
* Integração REST
* Envio automático de mensagens via Telegram

---

## 🔒 Observação

Por motivos de segurança, o Token do Bot do Telegram e o Chat ID utilizados durante o desenvolvimento foram removidos deste repositório.

---

## 👨‍💻 Autor

**Gustavo Flávio**

SAP Integration Suite | SAP BTP | Cloud Integration
