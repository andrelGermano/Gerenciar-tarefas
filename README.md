# Sistema de Gestão de Tarefas

Aplicação Java Web para gerenciamento de tarefas, desenvolvida para o processo seletivo ESIG Group.

## Itens implementados

- **a)** Aplicação Java Web com JavaServer Faces (JSF 2.2 / Mojarra)
- **b)** Persistência em banco de dados PostgreSQL
- **c)** JPA com Hibernate 5 como provider

## Funcionalidades

- Cadastrar tarefa (título, descrição, responsável, prioridade, deadline)
- Editar tarefa
- Excluir tarefa
- Listar tarefas com filtros (número, título/descrição, responsável, situação)
- Concluir tarefa (altera situação para "Concluída" e remove da listagem "Em andamento")

## Requisitos

- Java 11+
- Maven 3.6+
- PostgreSQL 12+
- Apache Tomcat 9

## Configuração do banco de dados

1. Crie o banco de dados `tarefas` no PostgreSQL:
   ```sql
   CREATE DATABASE tarefas;
   ```

2. Ajuste usuário e senha em `src/main/resources/META-INF/persistence.xml` se necessário:
   ```xml
   <property name="javax.persistence.jdbc.user" value="postgres"/>
   <property name="javax.persistence.jdbc.password" value="postgres"/>
   ```

   O Hibernate criará a tabela automaticamente na primeira execução (`hbm2ddl.auto=update`).

## Como executar

1. Clone ou baixe o projeto.

2. Na raiz do projeto, gere o WAR:
   ```bash
   mvn clean package
   ```

3. Copie o arquivo `target/tarefas.war` para a pasta `webapps` do Tomcat 9.

4. Inicie o Tomcat e acesse:
   ```
   http://localhost:8080/tarefas/
   ```
