# 🪙 Cripbet — API RESTful de Criptomoedas

**Cripbet** é uma API RESTful desenvolvida com **Spring Boot** que consome dados da **API pública CoinGecko**, oferecendo informações atualizadas sobre criptomoedas.  
O projeto tem como objetivo demonstrar o consumo de APIs externas, documentação com Swagger e boas práticas de desenvolvimento Java.

---

## 🚀 Tecnologias Utilizadas
- **Java 17+**
- **Spring Boot (Web, DevTools)**
- **OpenAPI / Swagger UI**
- **Maven**
- **CoinGecko API**

---

## 📡 Endpoints Principais

### 🔹 **Coin Controller**
Endpoints responsáveis por buscar informações de criptomoedas:

| Método | Endpoint | Descrição |
|:------:|-----------|-----------|
| **GET** | `/v1/coins/top-coins` | Retorna as 3 principais criptomoedas em dólar |
| **GET** | `/v1/coins/price/{coin}/{currency}` | Retorna o preço de uma criptomoeda específica em determinada moeda |
| **GET** | `/v1/coins/categorized` | Retorna uma lista de criptomoedas categorizadas |

---

## ⚙️ Como Executar o Projeto

### 1️⃣ Clonar o repositório
```bash
git clone https://github.com/JDeyvisson/Cripbet.git
```

### 2️⃣ Acessar a pasta do projeto
```bash
cd Cripbet
```

### 3️⃣ Executar o projeto com Maven
```bash
mvn spring-boot:run
```

### 4️⃣ Acessar a API
A aplicação estará disponível em:  
👉 `http://localhost:8080/swagger-ui/index.html`

---

## 🧩 Arquitetura Adicional

- Além da implementação básica da API, há uma branch específica que demonstra a aplicação do padrão de **arquitetura Composite**:

- **Branch:** arquitetura-composite

- **Descrição:** Implementa a arquitetura Composite no projeto, permitindo organizar os componentes da API de forma hierárquica e modular.

- **Objetivo:** Mostrar como estruturar componentes de forma que possam ser tratados de maneira uniforme, facilitando manutenção e expansão da aplicação.
