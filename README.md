# 📌 Sistema Web - DemoMV

Aplicação web desenvolvida com foco em **arquitetura MVC utilizando Spring Boot**, aplicando conceitos fundamentais de desenvolvimento **back-end com Java** e integração com banco de dados.

---

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido com base nos conceitos da disciplina de **Desenvolvimento Web Back-end**, com o objetivo de aplicar na prática:

* Arquitetura de sistemas Java Web (Jakarta EE)
* Padrão MVC (Model-View-Controller)
* Uso do ecossistema Spring
* Integração com banco de dados
* Validação e estruturação de aplicações web

## ⚙️ Configuração do Banco de Dados

⚠️ **IMPORTANTE**

Por questões de segurança, este projeto **não contém credenciais reais de acesso ao banco de dados**.

Para executar o projeto, é necessário ter o MySQL instalado e em execução.
Antes de executar, configure o arquivo:

```plaintext
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bd_mv?createDatabaseIfNotExist=true
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

---

## 🧠 Conceitos e Arquitetura Aplicados

### 🏗️ Arquitetura de Software

* Aplicação baseada no padrão **MVC (Model-View-Controller)**
* Separação de responsabilidades entre:

  * Camada de **Modelo (Model)**
  * Camada de **Controle (Controller)**
  * Camada de **Visão (View)**

---

### ☕ Java Web (Jakarta EE)

* Aplicação baseada nos princípios da plataforma **Java EE / Jakarta EE**
* Estrutura voltada para aplicações web robustas e escaláveis

---

### 🌱 Spring Framework

* Utilização do **Spring Boot** para configuração simplificada
* Uso de anotações como:

  * `@Controller`
  * `@Service`
  * `@Repository`
  * `@Autowired`
* Gerenciamento de dependências com Maven

---

### 🌐 Spring MVC

* Implementação de:

  * Controllers para gerenciamento de requisições
  * Rotas HTTP (GET e POST)
* Uso do padrão **Front Controller**

---

### 🎨 Camada de Visão

* Utilização de **Thymeleaf** integrado com HTML5
* Renderização dinâmica de páginas
* Comunicação entre backend e frontend

---

### 🗄️ Persistência de Dados

* Integração com banco de dados **MySQL**
* Uso de:

  * **JPA (Java Persistence API)**
  * ORM (Mapeamento Objeto-Relacional)
* Conceitos aplicados:

  * Entidades
  * Ciclo de vida de objetos persistentes
  * Padrão DAO (Data Access Object)

---

### 🔄 Camada de Serviço

* Implementação da camada de **Service**
* Organização da lógica de negócio
* Separação entre regras de negócio e acesso a dados

---

### 🔒 Validação e Tratamento

* Validação de dados no backend
* Uso de:

  * Bean Validation
  * Tratamento de erros
  * Feedback ao usuário

---

### 🧪 Testes (conceitual)

* Estrutura preparada para testes com **JUnit**
* Aplicação dos conceitos de:

  * Testes unitários
  * Testes de integração

---

### 🔗 Web Services e API REST (estrutura base)

* Projeto preparado para evolução para:

  * APIs REST
  * Retorno em formato JSON
  * Integração com outros sistemas

---

## 🚀 Tecnologias Utilizadas

* Java
* Spring Boot
* Spring MVC
* Thymeleaf
* MySQL
* Maven
* HTML5

---


```

---

## ▶️ Como Executar o Projeto

### Pré-requisitos

* Java 17+
* Maven
* MySQL em execução

---

### Execução

```bash
mvnw spring-boot:run
```

Acesse no navegador:

```
http://localhost:8080
```

---

## 🔒 Boas Práticas Aplicadas

* Separação em camadas (MVC)
* Uso de frameworks para produtividade
* Organização de código orientado a boas práticas
* Não versionamento de dados sensíveis

---

## 📈 Possíveis Evoluções

* Implementação completa de API REST
* Autenticação e autorização (Spring Security)
* Deploy em nuvem (AWS, Railway, etc.)
* Interface moderna com frameworks frontend

---

## 👨‍💻 Autor

Desenvolvido por Alan Pires 🚀
