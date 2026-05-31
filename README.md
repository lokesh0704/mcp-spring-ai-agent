# 🤖 MCP Spring AI App

This is a Spring Boot AI project that integrates **Spring AI**, **Groq LLM (LLaMA 3.1)**, and **MCP (Model Context Protocol)** to enable AI tool usage like filesystem access.

---

## 🚀 What this project does

This project allows users to:
- Chat with AI using a REST API
- Use Groq-hosted LLaMA 3.1 model
- Enable AI tool-calling via MCP
- Access local filesystem through MCP server

---

## 🧠 Features

- 🔹 AI chat endpoint using Spring AI
- 🔹 Groq API integration (fast LLM inference)
- 🔹 MCP tool calling support
- 🔹 Filesystem access via Node MCP server
- 🔹 Extensible AI agent architecture

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring AI
- Groq API (OpenAI-compatible)
- Node.js (MCP server)
- Model Context Protocol (MCP)

---

## 📦 Setup Instructions

### 1. Clone the repository
```bash
git clone https://github.com/your-username/mcp-app.git
cd mcp-app

---

### 2. Set API Key

**Windows (PowerShell):**
```bash
setx GROQ_API_KEY "your_api_key"

then run app

##3

Chat with AI

Endpoint:

POST /ai/chat?query=hello