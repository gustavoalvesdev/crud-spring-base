# CRUD Exemplo - Spring Boot + Thymeleaf + MySQL

Este é um projeto de exemplo de um **CRUD web** usando Spring Boot, Thymeleaf e MySQL.
Serve como referência para futuros projetos de aplicações web Java com banco de dados.

---

## Tecnologias utilizadas

* Java 21
* Spring Boot 3.5.6
* Spring Data JPA
* Thymeleaf
* MySQL
* Maven

---

## Estrutura do projeto

```
src
 └── main
     ├── java
     │    └── br/com/gustavoalvesdev/crudexemplo
     │          ├── CrudexemploApplication.java
     │          ├── controller
     │          ├── model
     │          └── repository
     └── resources
          ├── application.properties
          ├── static
          └── templates
               ├── index.html
               └── produtos/
                   ├── listar.html
                   ├── criar.html
                   └── editar.html
```

---

## Configuração do banco de dados

1. Crie um banco MySQL chamado `crudspring`:

```sql
CREATE DATABASE crudspring;
```

2. Atualize o `application.properties` com seu usuário e senha do MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crudspring
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

> `ddl-auto=update` cria ou atualiza automaticamente as tabelas a partir das entidades.

---

## Como rodar o projeto

1. Certifique-se de ter o Maven instalado.
2. Execute no terminal:

```bash
mvn clean spring-boot:run
```

3. Acesse a aplicação no navegador:

```
http://localhost:8080/
```

---

## Funcionalidades implementadas

* Listar produtos
* Criar novo produto
* Editar produto existente
* Excluir produto

---

## Observações

* Todas as views são renderizadas com **Thymeleaf**.
* O projeto está configurado para **MySQL**, mas pode ser adaptado para outros bancos alterando a URL e o dialect do Hibernate.
* Estrutura modular: `controller`, `model` e `repository` separados para facilitar manutenção.

---

## Referência para novos projetos

* Sempre criar pastas `templates` e `static` dentro de `resources`.
* Configurar `application.properties` antes de rodar a aplicação.
* Verificar sempre a versão do Spring Boot e dependências do Thymeleaf e MySQL.
