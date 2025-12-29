# Challenge Literalura

## Descrição

Aplicação Java construída com Maven que organiza uma pequena aplicação backend (provavelmente Spring Boot) para gerenciamento/consulta de autores e livros. O projeto contém camadas de modelos, repositórios, serviços, cliente de API, utilitários e uma view principal.

## Estrutura do projeto


```
├── 📁 .mvn
│   └── 📁 wrapper
│       └── 📄 maven-wrapper.properties
├── 📁 src
│   ├── 📁 main
│   │   ├── 📁 java
│   │   │   └── 📁 com
│   │   │       └── 📁 example
│   │   │           └── 📁 challenge_literalura
│   │   │               ├── 📁 client
│   │   │               │   └── ☕ ClientApi.java
│   │   │               ├── 📁 interfaces
│   │   │               │   └── ☕ IFormataDadosApi.java
│   │   │               ├── 📁 models
│   │   │               │   ├── ☕ AutorModel.java
│   │   │               │   ├── ☕ LivroModel.java
│   │   │               │   └── ☕ ResultModel.java
│   │   │               ├── 📁 records
│   │   │               │   ├── ☕ AutorRecord.java
│   │   │               │   ├── ☕ LivroRecord.java
│   │   │               │   └── ☕ ResultRecord.java
│   │   │               ├── 📁 repositories
│   │   │               │   ├── ☕ AutorRepository.java
│   │   │               │   └── ☕ LivroRepository.java
│   │   │               ├── 📁 services
│   │   │               │   ├── ☕ AutorService.java
│   │   │               │   └── ☕ LivroService.java
│   │   │               ├── 📁 utils
│   │   │               │   └── ☕ FormataDadosApi.java
│   │   │               ├── 📁 views
│   │   │               │   └── ☕ PrincipalView.java
│   │   │               └── ☕ ChallengeLiteraluraApplication.java
│   │   └── 📁 resources
│   │       └── 📄 application.properties
│   └── 📁 test
│       └── 📁 java
│           └── 📁 com
│               └── 📁 example
│                   └── 📁 challenge_literalura
│                       └── ☕ ChallengeLiteraluraApplicationTests.java
├── ⚙️ .gitattributes
├── ⚙️ .gitignore
├── 📝 README.md
├── 📄 mvnw
├── 📄 mvnw.cmd
└── ⚙️ pom.xml
```

## Configuração
As configurações da aplicação estão centralizadas no arquivo:

```
// Nome da aplicação
spring.application.name=challenge-literalura 
// URL de conexão com o banco
spring.datasource.url=jdbc:postgresql://{HOST}:{PORT}/{DATABASE}
// Crendenciais de acesso ao banco, sendo nome de usuario e senha
spring.datasource.username={USER}
spring.datasource.password={PASSWORD}
// Drive  JDBC 
spring.datasource.driver-class-name=org.postgresql.Driver
// Configurações do JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.format-sql=true

```
## 🧠 Responsabilidades das Principais Classes

### Classe Principal

- **ChallengeLiteraluraApplication**
  - Ponto de entrada da aplicação Spring Boot.
  - Responsável por inicializar o contexto da aplicação e executar o fluxo principal.

---

### Camada de Integração Externa

- **ClientApi**
  - Responsável por realizar chamadas HTTP para APIs externas.
  - Encapsula a lógica de consumo de dados externos, isolando essa responsabilidade do restante da aplicação.

- **IFormataDadosApi**
  - Interface que define o contrato para formatação e normalização dos dados retornados pela API externa.

- **FormataDadosApi**
  - Implementação da interface de formatação.
  - Converte os dados brutos da API em estruturas compatíveis com o domínio da aplicação.

---

### Camada de Domínio (Models)

- **AutorModel**
  - Representa a entidade Autor no domínio da aplicação.
  - Mapeada como entidade JPA para persistência em banco de dados.

- **LivroModel**
  - Representa a entidade Livro no domínio da aplicação.
  - Contém atributos e relacionamentos necessários para persistência e consulta.

- **ResultModel**
  - Estrutura auxiliar utilizada para representar resultados agregados ou compostos dentro da aplicação.

---

### Camada de Transferência de Dados (Records / DTOs)

- **AutorRecord**
  - DTO imutável utilizado para transportar dados de autores entre camadas.

- **LivroRecord**
  - DTO imutável utilizado para transportar dados de livros.

- **ResultRecord**
  - DTO utilizado para representar respostas estruturadas oriundas da API externa.

---

### Camada de Persistência

- **AutorRepository**
  - Interface JPA responsável pelas operações de acesso a dados da entidade Autor.

- **LivroRepository**
  - Interface JPA responsável pelas operações de acesso a dados da entidade Livro.

---

### Camada de Serviços

- **AutorService**
  - Contém as regras de negócio relacionadas aos autores.
  - Orquestra chamadas ao repositório e ao cliente de API quando necessário.

- **LivroService**
  - Contém as regras de negócio relacionadas aos livros.
  - Centraliza a lógica de consulta, persistência e validação de livros.

---

### Camada de Interface / Fluxo

- **PrincipalView**
  - Responsável pelo fluxo principal da aplicação.
  - Atua como ponto de interação, exibindo informações e acionando os serviços conforme a execução.


## 🛠️ Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- API REST (consumo externo)
- Banco de dados relacional
